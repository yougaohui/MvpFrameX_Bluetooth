package me.mvp.demo.app.utils;

import android.os.Environment;

import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.Utils;

import java.io.File;

import me.mvp.frame.utils.ProjectUtils;
/**
 * 数据库路径工具类
 * Created by gaohui.you on 2020/1/10 0010
 * Email:839939978@qq.com
 */
public class PathUtils {

    public static final String ROOT_DIR = "Android/data/"
            + AppUtils.getAppPackageName();
    public static final String DOWNLOAD_DIR = "download";
    public static final String CACHE_DIR = "cache";
    public static final String ICON_DIR = "icon";
    public static final String FILE_DIR = "file";
    public static final String LOG = "log";
    public static final String DB = "db";
    public static final String OTHER = "other";
    public static final String CAMERA = "camera";
    public static final String PATCH = "patch";
    public static final String OTA = "OTA";
    public static final String APK = "apk";

    /**
     * 判断SD卡是否挂载
     */
    public static boolean isSDCardAvailable() {
        if (Environment.MEDIA_MOUNTED.equals(Environment
                .getExternalStorageState())) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * 获取下载目录
     */
    public static String getDownloadDir() {
        return getDir(DOWNLOAD_DIR);
    }

    /**
     * 获取缓存目录
     */
    public static String getCacheDir() {
        return getDir(CACHE_DIR);
    }

    /**
     * 获取文件目录
     */
    public static String getFileDir() {
        return getDir(FILE_DIR);
    }

    /**
     * 获取icon目录
     */
    public static String getIconDir() {
        return getDir(ICON_DIR);
    }

    /**
     * 获取日志目录
     */
    public static String getLogDir() {
        return getDir(LOG);
    }

    /**
     * 获取数据库目录
     */
    public static String getDbDir() {
        return getDir(DB);
    }

    /**
     * 获取其他的文件目录
     */
    public static String getOtherDir() {
        return getDir(OTHER);
    }

    /**
     * 获取相机文件目录
     *
     * @return
     */
    public static String getCameraDir() {
        //这个路径要单独处理，不然系统相册会查看不了图片
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "/FitPro/" + CAMERA;
    }

    /**
     * 获取补丁目录
     *
     * @return
     */
    public static String getPatchDir() {
        return getDir(PATCH);
    }

    /**
     * 获取OTA目录
     *
     * @return
     */
    public static String getOTADir() {
        return getDir(OTA);
    }

    /**
     * 获取apk目录
     *
     * @return
     */
    public static String getAPKDir() {
        return getDir(APK);
    }

    /**
     * 获取应用目录，当SD卡存在时，获取SD卡上的目录，当SD卡不存在时，获取应用的cache目录
     */
    public static String getDir(String name) {
        StringBuilder sb = new StringBuilder();
        if (isSDCardAvailable()) {
            sb.append(getExternalStoragePath());
        } else {
            sb.append(getCachePath());
        }
        sb.append(name);
        sb.append(File.separator);
        String path = sb.toString();
        return path;
    }

    /**
     * 获取SD下的应用目录
     */
    public static String getExternalStoragePath() {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        sb.append(File.separator);
        sb.append(ROOT_DIR);
        sb.append(File.separator);
        return sb.toString();
    }

    /**
     * 获取应用的cache目录
     */
    public static String getCachePath() {
        File f = Utils.getApp().getCacheDir();
        if (null == f) {
            return Utils.getApp().getDatabasePath(ProjectUtils.PROJECT_NAME).getAbsolutePath();
        } else {
            return f.getAbsolutePath() + "/";
        }
    }

    /**
     * 获取文件目录
     */
    public static String getFilePath() {
        File f = Utils.getApp().getFilesDir();
        if (null == f) {
            return null;
        } else {
            return f.getAbsolutePath() + "/";
        }
    }
}