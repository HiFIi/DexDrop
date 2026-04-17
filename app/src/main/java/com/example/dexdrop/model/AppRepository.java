package com.example.dexdrop.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppRepository {
    private static final List<AppModel> appList = new ArrayList<>();

    static {
        appList.add(new AppModel("DexDrop", "DexDrop"));
        appList.add(new AppModel("AndroidEasterEggs", "AndroidEasterEggs"));
        appList.add(new AppModel("Aurora", "AuroraStore"));
        appList.add(new AppModel("Breezy", "Breezy"));
        appList.add(new AppModel("ColorBlendr", "ColorBlendr"));
        appList.add(new AppModel("Lawnchair", "Lawnchair"));
        appList.add(new AppModel("LawnIcons", "LawnIcons"));
        appList.add(new AppModel("Material Design Components", "material-components/material-components-android"));
        appList.add(new AppModel("Newpipe", "TeamNewPipe/NewPipe"));
        appList.add(new AppModel("PixelPlay", "PixelPlay"));
        appList.add(new AppModel("Tack", "Tack"));
        appList.add(new AppModel("Tomato", "Tomato"));
        appList.add(new AppModel("Wikipedia", "WikipediaAndroidApp"));
        appList.add(new AppModel("Xtra", "Xtra"));
        appList.add(new AppModel("YTDnlis", "YTDnlis"));
    }

    public static List<AppModel> getAppList() {
        return Collections.unmodifiableList(appList);
    }

    public static AppModel getApp(int position) {
        return appList.get(position);
    }

    public static int getAppCount() {
        return appList.size();
    }
}

