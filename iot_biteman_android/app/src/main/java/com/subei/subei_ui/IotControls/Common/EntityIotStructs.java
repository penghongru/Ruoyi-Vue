package com.subei.subei_ui.IotControls.Common;

import java.util.ArrayList;
import java.util.List;

public class EntityIotStructs {
    List<EntityIotStruct> Rows= new ArrayList<>();

    public void Add(EntityIotStruct iotStruct){
        if (iotStruct!=null && iotStruct.Id>0){
            Rows.add(iotStruct);
        }
    }

    public List<EntityIotStruct> GetRows(){
        return Rows;
    }
}
