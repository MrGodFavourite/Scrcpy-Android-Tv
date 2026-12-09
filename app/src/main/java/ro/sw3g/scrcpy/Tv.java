package ro.sw3g.scrcpy;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

/** Android TV / D-pad helpers: TV detection and a visible focus ring for every control. */
final class Tv {
    private Tv(){}

    /** True on Android TV, or on any device without a touchscreen. */
    static boolean isTv(Context context){
        UiModeManager modes=(UiModeManager)context.getSystemService(Context.UI_MODE_SERVICE);
        if(modes!=null&&modes.getCurrentModeType()==Configuration.UI_MODE_TYPE_TELEVISION)return true;
        return !context.getPackageManager().hasSystemFeature("android.hardware.touchscreen");
    }

    private static Drawable ring(float density){
        GradientDrawable focused=new GradientDrawable();
        focused.setColor(0x2280d5ff);focused.setCornerRadius(14*density);focused.setStroke((int)(3*density+.5f),0xff80d5ff);
        StateListDrawable states=new StateListDrawable();
        states.addState(new int[]{android.R.attr.state_focused},focused);
        states.addState(new int[]{},new ColorDrawable(0));
        return states;
    }

    /**
     * Gives buttons, switches, spinners and text fields a bright focus ring the first time they
     * receive D-pad focus. Works for the activity window and for dialog windows.
     */
    static void watch(Window window,float density){
        if(window==null)return;
        window.getDecorView().getViewTreeObserver().addOnGlobalFocusChangeListener((oldFocus,newFocus)->{
            if(newFocus==null||newFocus.getForeground()!=null)return;
            if(newFocus instanceof Button||newFocus instanceof EditText||newFocus instanceof Spinner){
                newFocus.setDefaultFocusHighlightEnabled(false);
                newFocus.setForeground(ring(density));
            }
        });
    }
}
