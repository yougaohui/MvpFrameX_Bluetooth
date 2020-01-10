package me.mvp.demo.entity;

import com.google.gson.annotations.SerializedName;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Created by gaohui.you on 2019/12/16 0016
 * Email:839939978@qq.com
 */
@Entity(tableName = "Bus")
public class Bus {
    @PrimaryKey(autoGenerate = true)
    private int ids;
    @SerializedName("name")
    String name;

    public int getIds() {
        return ids;
    }

    public void setIds(int ids) {
        this.ids = ids;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
