package xyz.mooma0750.pixwall

import android.content.Context
import android.os.FileObserver
import android.os.Handler
import android.os.Looper

/**
 * config.json の入れ替えを見張り、壁紙のエンジンに知らせる。プロセスに1つだけ置く。
 *
 * 同じプロセスで同じフォルダーを見張る FileObserver を2つ作ると、inotify の見張りを共有するので、片方の
 * stopWatching でもう片方にも届かなくなる。OS のプレビューから壁紙にすると、プレビューのエンジンが閉じるときに
 * ホーム画面のエンジンの見張りまで外れ、設定を変えても壁紙が追いつかなかった（2026-12-03）。
 * そこで見張りは1つにし、エンジンごとの受け手を数えて、受け手がいなくなったときだけ止める。
 * add・remove と受け手の呼び出しは主のスレッドで行う
 */
object ConfigWatcher {
    private val main = Handler(Looper.getMainLooper())
    private val listeners = LinkedHashSet<() -> Unit>()
    private var observer: FileObserver? = null

    fun add(context: Context, listener: () -> Unit) {
        listeners += listener
        if (observer != null) return
        observer = object : FileObserver(context.filesDir, MOVED_TO or CLOSE_WRITE) {
            override fun onEvent(event: Int, path: String?) {
                if (path == ConfigStore.FILE_NAME) main.post { listeners.toList().forEach { it() } }
            }
        }.also { it.startWatching() }
    }

    fun remove(listener: () -> Unit) {
        listeners -= listener
        if (listeners.isNotEmpty()) return
        observer?.stopWatching()
        observer = null
    }
}
