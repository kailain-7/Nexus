package min.browser;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import java.io.File;

public class W extends Service {
    @Override
    public IBinder onBind(Intent i) {
        return null;
    }

    @Override
    public int onStartCommand(Intent i, int flags, int id) {
        return START_NOT_STICKY;
    }

    @Override
    public void onTaskRemoved(Intent i) {
        wipeAll(this);
    }

    static void wipeAll(Context c) {
        ActivityManager am = (ActivityManager) c.getSystemService(Context.ACTIVITY_SERVICE);
        if (am.clearApplicationUserData()) return;
        clean(c);
        android.os.Process.killProcess(android.os.Process.myPid());
    }

    static void clean(Context c) {
        wipe(c.getCacheDir());
        wipe(c.getCodeCacheDir());
        wipe(c.getDir("webview", Context.MODE_PRIVATE));
    }

    private static void wipe(File dir) {
        File[] files = dir.listFiles();
        if (files == null) return;
        for (File f : files) {
            if (f.isDirectory()) wipe(f);
            f.delete();
        }
    }
}
