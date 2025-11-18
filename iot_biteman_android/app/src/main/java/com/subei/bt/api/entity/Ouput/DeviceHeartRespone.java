package com.subei.bt.api.entity.Ouput;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DeviceHeartRespone implements Serializable {

    public String deviceImei;
    public String deviceVersion;
    public String devicePhotoLogo;
    public String devicePhotoBg;
    public long deviceCompanyId;
    public Integer deviceFaceCount;
    public List<DeviceBannerDTO> deviceBanner;
    public List<DeviceModeDTO> deviceMode;

    public static class DeviceBannerDTO {
        public Integer id;
        public String bannerDateStart;
        public String bannerDateEnd;
        public String bannerCode;
        public String bannerTitle;
        public String bannerPhoto;
        public List<BannerPhotosDTO> bannerPhotos;
        public Integer bannerSwiperInterval;

        public static class BannerPhotosDTO {
            public String name;
            public String url;
            public String uid;
            public Object status;
        }
    }

    public static class DeviceModeDTO {
        public Integer typeId;
        public String typeName;
        public String typeImg;
        public Integer typeWeight;
    }

    ////////////////////////////////////////////
    public static DeviceHeartRespone JsonToEntity(String json) {

        GsonBuilder builder = new GsonBuilder();
        Gson gson = builder.create();
        Type type = new TypeToken<DeviceHeartRespone>() {
        }.getType();

        return gson.fromJson(json, type);
    }

    public static List<DeviceBannerDTO> JsonToEntity_Banners(String json) {
        try {
            GsonBuilder builder = new GsonBuilder();
            Gson gson = builder.create();
            Type type = new TypeToken<List<DeviceBannerDTO>>() {
            }.getType();
            return gson.fromJson(json, type);
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

    public static String EntityToJson_Banners(List<DeviceBannerDTO> banners) {
        try {
            GsonBuilder builder = new GsonBuilder();
            Gson gson = builder.create();
            return gson.toJson(banners);
        } catch (Exception ex) {
            return "";
        }
    }

}
