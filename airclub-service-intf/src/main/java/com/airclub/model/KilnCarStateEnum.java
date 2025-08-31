package com.airclub.model;

/***
 * 窑车状态
 * 【使用-状态机-控制状态有续变更】
 */
public enum KilnCarStateEnum {
    F("空闲", "F"){
        @Override
        public KilnCarStateEnum nextState() {
            return R;
        }
    },
    R("装窑中", "R") {
        @Override
        public KilnCarStateEnum nextState() {
            return W;
        }
    },
    W("烧制中", "W") {
        @Override
        public KilnCarStateEnum nextState() {
            return F;
        }
    },
    M("维修", "M") {
        @Override
        public KilnCarStateEnum nextState() {
            return F;
        }
    },
    B("故障", "B") {
        @Override
        public KilnCarStateEnum nextState() {
            return B;
        }
    },
    unknown("unknown", "unknown"){
        @Override
        public KilnCarStateEnum nextState() {
            return F;
        }
    };

    // 描述
    private String describe;

    private String index;

    // 构造方法
    KilnCarStateEnum(String describe, String index) {
        this.describe = describe;
        this.index = index;
    }

    // 普通方法
    public static KilnCarStateEnum getKilnCarStateEnum(String index) {
        for (KilnCarStateEnum kilnCarStateEnum : KilnCarStateEnum.values()) {
            if (kilnCarStateEnum.getIndex().equalsIgnoreCase(index)) {
                return kilnCarStateEnum;
            }
        }
        return KilnCarStateEnum.unknown;
    }

    // 普通方法
    public static String getName(String index) {
        for (KilnCarStateEnum kilnCarStateEnum : KilnCarStateEnum.values()) {
            if (kilnCarStateEnum.getIndex().equalsIgnoreCase(index)) {
                return kilnCarStateEnum.describe;
            }
        }
        return KilnCarStateEnum.unknown.describe;
    }

    public String getDescribe() {
        return describe;
    }

    public String getIndex() {
        return index;
    }

    public abstract KilnCarStateEnum nextState();
}
