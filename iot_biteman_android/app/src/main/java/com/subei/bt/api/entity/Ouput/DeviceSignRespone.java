package com.subei.bt.api.entity.Ouput;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DeviceSignRespone implements Serializable {


    /**
     * deviceImei : 801610110349644
     * deviceName : 速贝种子催生-刘浩
     * deviceVersion : 23060510
     * devicePhotoLogo :
     * devicePhotoBg :
     * deviceCompanyId : 15
     * deviceFaceCount : 0
     * deviceSettingShop : [{"ProductTypePhotoPath":"","detail_Products":[{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg","ProductNo":"","ProductName":"油麦菜","ProductUnit":"","ProductPrice":1.2,"ProductType":425078901739653,"ProductTypeName":"蔬菜种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425089242554501},{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954173329_1d215370.jpg","ProductNo":"","ProductName":"大土豆","ProductUnit":"","ProductPrice":0.5,"ProductType":425078901739653,"ProductTypeName":"蔬菜种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954173329_1d215370.jpg","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425119634448517}],"ProductTypeCode":"","ProductTypeName":"蔬菜种子","ProductTypePhoto":"","ProductTypePid":0,"ProductTypePname":"","ProductTypeCompanyId":14,"ProductTypeCompanyId1":15,"ProductTypeCompanyName":"","ProductTypeCompanyName1":"","Id":425078901739653},{"ProductTypePhotoPath":"","detail_Products":[{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954215627_0427802f.png","ProductNo":"","ProductName":"草莓","ProductUnit":"","ProductPrice":1.5,"ProductType":425095397732485,"ProductTypeName":"水果种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954215627_0427802f.png","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425095686533253}],"ProductTypeCode":"","ProductTypeName":"水果种子","ProductTypePhoto":"","ProductTypePid":0,"ProductTypePname":"","ProductTypeCompanyId":14,"ProductTypeCompanyId1":15,"ProductTypeCompanyName":"","ProductTypeCompanyName1":"","Id":425095397732485}]
     */

    private String deviceImei;
    private String deviceName;
    private String deviceVersion;
    private String devicePhotoLogo;
    private String devicePhotoBg;
    private int deviceCompanyId;
    private int deviceFaceCount;
    private List<DeviceSettingShopBean> deviceSettingShop;

    public String getDeviceImei() {
        return deviceImei;
    }

    public void setDeviceImei(String deviceImei) {
        this.deviceImei = deviceImei;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceVersion() {
        return deviceVersion;
    }

    public void setDeviceVersion(String deviceVersion) {
        this.deviceVersion = deviceVersion;
    }

    public String getDevicePhotoLogo() {
        return devicePhotoLogo;
    }

    public void setDevicePhotoLogo(String devicePhotoLogo) {
        this.devicePhotoLogo = devicePhotoLogo;
    }

    public String getDevicePhotoBg() {
        return devicePhotoBg;
    }

    public void setDevicePhotoBg(String devicePhotoBg) {
        this.devicePhotoBg = devicePhotoBg;
    }

    public int getDeviceCompanyId() {
        return deviceCompanyId;
    }

    public void setDeviceCompanyId(int deviceCompanyId) {
        this.deviceCompanyId = deviceCompanyId;
    }

    public int getDeviceFaceCount() {
        return deviceFaceCount;
    }

    public void setDeviceFaceCount(int deviceFaceCount) {
        this.deviceFaceCount = deviceFaceCount;
    }

    public List<DeviceSettingShopBean> getDeviceSettingShop() {
        return deviceSettingShop;
    }

    public void setDeviceSettingShop(List<DeviceSettingShopBean> deviceSettingShop) {
        this.deviceSettingShop = deviceSettingShop;
    }

    public static class InfoBean {
        /**
         * deviceImei : 801610110349644
         * deviceName : 速贝种子催生-刘浩
         * deviceVersion : 23060510
         * devicePhotoLogo :
         * devicePhotoBg :
         * deviceCompanyId : 15
         * deviceFaceCount : 0
         * deviceSettingShop : [{"ProductTypePhotoPath":"","detail_Products":[{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg","ProductNo":"","ProductName":"油麦菜","ProductUnit":"","ProductPrice":1.2,"ProductType":425078901739653,"ProductTypeName":"蔬菜种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425089242554501},{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954173329_1d215370.jpg","ProductNo":"","ProductName":"大土豆","ProductUnit":"","ProductPrice":0.5,"ProductType":425078901739653,"ProductTypeName":"蔬菜种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954173329_1d215370.jpg","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425119634448517}],"ProductTypeCode":"","ProductTypeName":"蔬菜种子","ProductTypePhoto":"","ProductTypePid":0,"ProductTypePname":"","ProductTypeCompanyId":14,"ProductTypeCompanyId1":15,"ProductTypeCompanyName":"","ProductTypeCompanyName1":"","Id":425078901739653},{"ProductTypePhotoPath":"","detail_Products":[{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954215627_0427802f.png","ProductNo":"","ProductName":"草莓","ProductUnit":"","ProductPrice":1.5,"ProductType":425095397732485,"ProductTypeName":"水果种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954215627_0427802f.png","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425095686533253}],"ProductTypeCode":"","ProductTypeName":"水果种子","ProductTypePhoto":"","ProductTypePid":0,"ProductTypePname":"","ProductTypeCompanyId":14,"ProductTypeCompanyId1":15,"ProductTypeCompanyName":"","ProductTypeCompanyName1":"","Id":425095397732485}]
         */

        private String deviceImei;
        private String deviceName;
        private String deviceVersion;
        private String devicePhotoLogo;
        private String devicePhotoBg;
        private int deviceCompanyId;
        private int deviceFaceCount;
        private List<DeviceSettingShopBean> deviceSettingShop;

        public String getDeviceImei() {
            return deviceImei;
        }

        public void setDeviceImei(String deviceImei) {
            this.deviceImei = deviceImei;
        }

        public String getDeviceName() {
            return deviceName;
        }

        public void setDeviceName(String deviceName) {
            this.deviceName = deviceName;
        }

        public String getDeviceVersion() {
            return deviceVersion;
        }

        public void setDeviceVersion(String deviceVersion) {
            this.deviceVersion = deviceVersion;
        }

        public String getDevicePhotoLogo() {
            return devicePhotoLogo;
        }

        public void setDevicePhotoLogo(String devicePhotoLogo) {
            this.devicePhotoLogo = devicePhotoLogo;
        }

        public String getDevicePhotoBg() {
            return devicePhotoBg;
        }

        public void setDevicePhotoBg(String devicePhotoBg) {
            this.devicePhotoBg = devicePhotoBg;
        }

        public int getDeviceCompanyId() {
            return deviceCompanyId;
        }

        public void setDeviceCompanyId(int deviceCompanyId) {
            this.deviceCompanyId = deviceCompanyId;
        }

        public int getDeviceFaceCount() {
            return deviceFaceCount;
        }

        public void setDeviceFaceCount(int deviceFaceCount) {
            this.deviceFaceCount = deviceFaceCount;
        }

        public List<DeviceSettingShopBean> getDeviceSettingShop() {
            return deviceSettingShop;
        }

        public void setDeviceSettingShop(List<DeviceSettingShopBean> deviceSettingShop) {
            this.deviceSettingShop = deviceSettingShop;
        }

        public static class DeviceSettingShopBean {
            /**
             * ProductTypePhotoPath :
             * detail_Products : [{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg","ProductNo":"","ProductName":"油麦菜","ProductUnit":"","ProductPrice":1.2,"ProductType":425078901739653,"ProductTypeName":"蔬菜种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425089242554501},{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954173329_1d215370.jpg","ProductNo":"","ProductName":"大土豆","ProductUnit":"","ProductPrice":0.5,"ProductType":425078901739653,"ProductTypeName":"蔬菜种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954173329_1d215370.jpg","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425119634448517}]
             * ProductTypeCode :
             * ProductTypeName : 蔬菜种子
             * ProductTypePhoto :
             * ProductTypePid : 0
             * ProductTypePname :
             * ProductTypeCompanyId : 14
             * ProductTypeCompanyId1 : 15
             * ProductTypeCompanyName :
             * ProductTypeCompanyName1 :
             * Id : 425078901739653
             */

            private String ProductTypePhotoPath;
            private String ProductTypeCode;
            private String ProductTypeName;
            private String ProductTypePhoto;
            private int ProductTypePid;
            private String ProductTypePname;
            private int ProductTypeCompanyId;
            private int ProductTypeCompanyId1;
            private String ProductTypeCompanyName;
            private String ProductTypeCompanyName1;
            private long Id;
            private List<DetailProductsBean> detail_Products;

            public String getProductTypePhotoPath() {
                return ProductTypePhotoPath;
            }

            public void setProductTypePhotoPath(String ProductTypePhotoPath) {
                this.ProductTypePhotoPath = ProductTypePhotoPath;
            }

            public String getProductTypeCode() {
                return ProductTypeCode;
            }

            public void setProductTypeCode(String ProductTypeCode) {
                this.ProductTypeCode = ProductTypeCode;
            }

            public String getProductTypeName() {
                return ProductTypeName;
            }

            public void setProductTypeName(String ProductTypeName) {
                this.ProductTypeName = ProductTypeName;
            }

            public String getProductTypePhoto() {
                return ProductTypePhoto;
            }

            public void setProductTypePhoto(String ProductTypePhoto) {
                this.ProductTypePhoto = ProductTypePhoto;
            }

            public int getProductTypePid() {
                return ProductTypePid;
            }

            public void setProductTypePid(int ProductTypePid) {
                this.ProductTypePid = ProductTypePid;
            }

            public String getProductTypePname() {
                return ProductTypePname;
            }

            public void setProductTypePname(String ProductTypePname) {
                this.ProductTypePname = ProductTypePname;
            }

            public int getProductTypeCompanyId() {
                return ProductTypeCompanyId;
            }

            public void setProductTypeCompanyId(int ProductTypeCompanyId) {
                this.ProductTypeCompanyId = ProductTypeCompanyId;
            }

            public int getProductTypeCompanyId1() {
                return ProductTypeCompanyId1;
            }

            public void setProductTypeCompanyId1(int ProductTypeCompanyId1) {
                this.ProductTypeCompanyId1 = ProductTypeCompanyId1;
            }

            public String getProductTypeCompanyName() {
                return ProductTypeCompanyName;
            }

            public void setProductTypeCompanyName(String ProductTypeCompanyName) {
                this.ProductTypeCompanyName = ProductTypeCompanyName;
            }

            public String getProductTypeCompanyName1() {
                return ProductTypeCompanyName1;
            }

            public void setProductTypeCompanyName1(String ProductTypeCompanyName1) {
                this.ProductTypeCompanyName1 = ProductTypeCompanyName1;
            }

            public long getId() {
                return Id;
            }

            public void setId(long Id) {
                this.Id = Id;
            }

            public List<DetailProductsBean> getDetail_Products() {
                return detail_Products;
            }

            public void setDetail_Products(List<DetailProductsBean> detail_Products) {
                this.detail_Products = detail_Products;
            }

            public static class DetailProductsBean {
                /**
                 * ProductPhotoPath : https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg
                 * ProductNo :
                 * ProductName : 油麦菜
                 * ProductUnit :
                 * ProductPrice : 1.2
                 * ProductType : 425078901739653
                 * ProductTypeName : 蔬菜种子
                 * ProductPhoto : https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg
                 * ProductParamWork : null
                 * ProductCompanyId : 14
                 * ProductCompanyId1 : 15
                 * ProductCompanyName :
                 * ProductCompanyName1 :
                 * Id : 425089242554501
                 */

                private String ProductPhotoPath;
                private String ProductNo;
                private String ProductName;
                private String ProductUnit;
                private double ProductPrice;
                private long ProductType;
                private String ProductTypeName;
                private String ProductPhoto;
                private Object ProductParamWork;
                private int ProductCompanyId;
                private int ProductCompanyId1;
                private String ProductCompanyName;
                private String ProductCompanyName1;
                private long Id;

                public String getProductPhotoPath() {
                    return ProductPhotoPath;
                }

                public void setProductPhotoPath(String ProductPhotoPath) {
                    this.ProductPhotoPath = ProductPhotoPath;
                }

                public String getProductNo() {
                    return ProductNo;
                }

                public void setProductNo(String ProductNo) {
                    this.ProductNo = ProductNo;
                }

                public String getProductName() {
                    return ProductName;
                }

                public void setProductName(String ProductName) {
                    this.ProductName = ProductName;
                }

                public String getProductUnit() {
                    return ProductUnit;
                }

                public void setProductUnit(String ProductUnit) {
                    this.ProductUnit = ProductUnit;
                }

                public double getProductPrice() {
                    return ProductPrice;
                }

                public void setProductPrice(double ProductPrice) {
                    this.ProductPrice = ProductPrice;
                }

                public long getProductType() {
                    return ProductType;
                }

                public void setProductType(long ProductType) {
                    this.ProductType = ProductType;
                }

                public String getProductTypeName() {
                    return ProductTypeName;
                }

                public void setProductTypeName(String ProductTypeName) {
                    this.ProductTypeName = ProductTypeName;
                }

                public String getProductPhoto() {
                    return ProductPhoto;
                }

                public void setProductPhoto(String ProductPhoto) {
                    this.ProductPhoto = ProductPhoto;
                }

                public Object getProductParamWork() {
                    return ProductParamWork;
                }

                public void setProductParamWork(Object ProductParamWork) {
                    this.ProductParamWork = ProductParamWork;
                }

                public int getProductCompanyId() {
                    return ProductCompanyId;
                }

                public void setProductCompanyId(int ProductCompanyId) {
                    this.ProductCompanyId = ProductCompanyId;
                }

                public int getProductCompanyId1() {
                    return ProductCompanyId1;
                }

                public void setProductCompanyId1(int ProductCompanyId1) {
                    this.ProductCompanyId1 = ProductCompanyId1;
                }

                public String getProductCompanyName() {
                    return ProductCompanyName;
                }

                public void setProductCompanyName(String ProductCompanyName) {
                    this.ProductCompanyName = ProductCompanyName;
                }

                public String getProductCompanyName1() {
                    return ProductCompanyName1;
                }

                public void setProductCompanyName1(String ProductCompanyName1) {
                    this.ProductCompanyName1 = ProductCompanyName1;
                }

                public long getId() {
                    return Id;
                }

                public void setId(long Id) {
                    this.Id = Id;
                }
            }
        }
    }

    public static class DeviceSettingShopBean {
        /**
         * ProductTypePhotoPath :
         * detail_Products : [{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg","ProductNo":"","ProductName":"油麦菜","ProductUnit":"","ProductPrice":1.2,"ProductType":425078901739653,"ProductTypeName":"蔬菜种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425089242554501},{"ProductPhotoPath":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954173329_1d215370.jpg","ProductNo":"","ProductName":"大土豆","ProductUnit":"","ProductPrice":0.5,"ProductType":425078901739653,"ProductTypeName":"蔬菜种子","ProductPhoto":"https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685954173329_1d215370.jpg","ProductParamWork":null,"ProductCompanyId":14,"ProductCompanyId1":15,"ProductCompanyName":"","ProductCompanyName1":"","Id":425119634448517}]
         * ProductTypeCode :
         * ProductTypeName : 蔬菜种子
         * ProductTypePhoto :
         * ProductTypePid : 0
         * ProductTypePname :
         * ProductTypeCompanyId : 14
         * ProductTypeCompanyId1 : 15
         * ProductTypeCompanyName :
         * ProductTypeCompanyName1 :
         * Id : 425078901739653
         */

        private String ProductTypePhotoPath;
        private String ProductTypeCode;
        private String ProductTypeName;
        private String ProductTypePhoto;
        private int ProductTypePid;
        private String ProductTypePname;
        private int ProductTypeCompanyId;
        private int ProductTypeCompanyId1;
        private String ProductTypeCompanyName;
        private String ProductTypeCompanyName1;
        private long Id;
        private List<DetailProductsBean> detail_Products;

        public String getProductTypePhotoPath() {
            return ProductTypePhotoPath;
        }

        public void setProductTypePhotoPath(String ProductTypePhotoPath) {
            this.ProductTypePhotoPath = ProductTypePhotoPath;
        }

        public String getProductTypeCode() {
            return ProductTypeCode;
        }

        public void setProductTypeCode(String ProductTypeCode) {
            this.ProductTypeCode = ProductTypeCode;
        }

        public String getProductTypeName() {
            return ProductTypeName;
        }

        public void setProductTypeName(String ProductTypeName) {
            this.ProductTypeName = ProductTypeName;
        }

        public String getProductTypePhoto() {
            return ProductTypePhoto;
        }

        public void setProductTypePhoto(String ProductTypePhoto) {
            this.ProductTypePhoto = ProductTypePhoto;
        }

        public int getProductTypePid() {
            return ProductTypePid;
        }

        public void setProductTypePid(int ProductTypePid) {
            this.ProductTypePid = ProductTypePid;
        }

        public String getProductTypePname() {
            return ProductTypePname;
        }

        public void setProductTypePname(String ProductTypePname) {
            this.ProductTypePname = ProductTypePname;
        }

        public int getProductTypeCompanyId() {
            return ProductTypeCompanyId;
        }

        public void setProductTypeCompanyId(int ProductTypeCompanyId) {
            this.ProductTypeCompanyId = ProductTypeCompanyId;
        }

        public int getProductTypeCompanyId1() {
            return ProductTypeCompanyId1;
        }

        public void setProductTypeCompanyId1(int ProductTypeCompanyId1) {
            this.ProductTypeCompanyId1 = ProductTypeCompanyId1;
        }

        public String getProductTypeCompanyName() {
            return ProductTypeCompanyName;
        }

        public void setProductTypeCompanyName(String ProductTypeCompanyName) {
            this.ProductTypeCompanyName = ProductTypeCompanyName;
        }

        public String getProductTypeCompanyName1() {
            return ProductTypeCompanyName1;
        }

        public void setProductTypeCompanyName1(String ProductTypeCompanyName1) {
            this.ProductTypeCompanyName1 = ProductTypeCompanyName1;
        }

        public long getId() {
            return Id;
        }

        public void setId(long Id) {
            this.Id = Id;
        }

        public List<DetailProductsBean> getDetail_Products() {
            return detail_Products;
        }

        public void setDetail_Products(List<DetailProductsBean> detail_Products) {
            this.detail_Products = detail_Products;
        }

        public static class DetailProductsBean {
            /**
             * ProductPhotoPath : https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg
             * ProductNo :
             * ProductName : 油麦菜
             * ProductUnit :
             * ProductPrice : 1.2
             * ProductType : 425078901739653
             * ProductTypeName : 蔬菜种子
             * ProductPhoto : https://szkuaiya.oss-cn-guangzhou.aliyuncs.com/photo_seed/1685950694022_13ee504e.jpeg
             * ProductParamWork : null
             * ProductCompanyId : 14
             * ProductCompanyId1 : 15
             * ProductCompanyName :
             * ProductCompanyName1 :
             * Id : 425089242554501
             */

            private String ProductPhotoPath;
            private String ProductNo;
            private String ProductName;
            private String ProductUnit;
            private double ProductPrice;
            private long ProductType;
            private String ProductTypeName;
            private String ProductPhoto;
            private Object ProductParamWork;
            private int ProductCompanyId;
            private int ProductCompanyId1;
            private String ProductCompanyName;
            private String ProductCompanyName1;
            private long Id;

            public String getProductPhotoPath() {
                return ProductPhotoPath;
            }

            public void setProductPhotoPath(String ProductPhotoPath) {
                this.ProductPhotoPath = ProductPhotoPath;
            }

            public String getProductNo() {
                return ProductNo;
            }

            public void setProductNo(String ProductNo) {
                this.ProductNo = ProductNo;
            }

            public String getProductName() {
                return ProductName;
            }

            public void setProductName(String ProductName) {
                this.ProductName = ProductName;
            }

            public String getProductUnit() {
                return ProductUnit;
            }

            public void setProductUnit(String ProductUnit) {
                this.ProductUnit = ProductUnit;
            }

            public double getProductPrice() {
                return ProductPrice;
            }

            public void setProductPrice(double ProductPrice) {
                this.ProductPrice = ProductPrice;
            }

            public long getProductType() {
                return ProductType;
            }

            public void setProductType(long ProductType) {
                this.ProductType = ProductType;
            }

            public String getProductTypeName() {
                return ProductTypeName;
            }

            public void setProductTypeName(String ProductTypeName) {
                this.ProductTypeName = ProductTypeName;
            }

            public String getProductPhoto() {
                return ProductPhoto;
            }

            public void setProductPhoto(String ProductPhoto) {
                this.ProductPhoto = ProductPhoto;
            }

            public Object getProductParamWork() {
                return ProductParamWork;
            }

            public void setProductParamWork(Object ProductParamWork) {
                this.ProductParamWork = ProductParamWork;
            }

            public int getProductCompanyId() {
                return ProductCompanyId;
            }

            public void setProductCompanyId(int ProductCompanyId) {
                this.ProductCompanyId = ProductCompanyId;
            }

            public int getProductCompanyId1() {
                return ProductCompanyId1;
            }

            public void setProductCompanyId1(int ProductCompanyId1) {
                this.ProductCompanyId1 = ProductCompanyId1;
            }

            public String getProductCompanyName() {
                return ProductCompanyName;
            }

            public void setProductCompanyName(String ProductCompanyName) {
                this.ProductCompanyName = ProductCompanyName;
            }

            public String getProductCompanyName1() {
                return ProductCompanyName1;
            }

            public void setProductCompanyName1(String ProductCompanyName1) {
                this.ProductCompanyName1 = ProductCompanyName1;
            }

            public long getId() {
                return Id;
            }

            public void setId(long Id) {
                this.Id = Id;
            }
        }
    }

    ////////////////////////////////////////////
    public static DeviceSignRespone JsonToEntity(String json) {

        GsonBuilder builder = new GsonBuilder();
        Gson gson = builder.create();
        Type type = new TypeToken<DeviceSignRespone>() {
        }.getType();

        return gson.fromJson(json, type);
    }

    public static List<DeviceSignRespone> JsonToEntity_Shop(String json) {
        try {
            GsonBuilder builder = new GsonBuilder();
            Gson gson = builder.create();
            Type type = new TypeToken<List<DeviceSignRespone>>() {
            }.getType();
            return gson.fromJson(json, type);
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

    public static String EntityToJson_Shop(List<DeviceSignRespone> banners) {
        try {
            GsonBuilder builder = new GsonBuilder();
            Gson gson = builder.create();
            return gson.toJson(banners);
        } catch (Exception ex) {
            return "";
        }
    }
}
