package me.mvp.demo.entity;

import java.util.List;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

/**
 * Created by gaohui.you on 2019/12/16 0016
 * Email:839939978@qq.com
 */
@Dao
public interface BusDao {

    @Query("SELECT * FROM Bus")
    List<Bus> getAll();

    @Insert
    void insertAll(Bus... Buses);
}
