
package com.android.customlgl;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;

public class Main {

    static {
        System.loadLibrary("CustomLGL");
    }

    private static native void CheckOverlayPermission(Context context);

    public static void StartWithoutPermission(Context context) {
        CrashHandler.init(context);

        if (context instanceof Activity) {
            Menu menu = new Menu(context);
            menu.SetWindowManagerActivity();
            menu.ShowMenu();
        } else {
            Toast.makeText(
                context,
                "Failed to launch the mod menu",
                Toast.LENGTH_LONG
            ).show();
        }
    }

    public static void Start(Context context) {
        CrashHandler.init(context);
        CheckOverlayPermission(context);
    }
}
