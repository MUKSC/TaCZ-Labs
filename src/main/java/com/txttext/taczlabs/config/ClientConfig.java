package com.txttext.taczlabs.config;

import com.txttext.taczlabs.config.fileconfig.HudConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/*
    这里是初始化所有客户端配置的地方
*/
public class ClientConfig {
    public static ModConfigSpec init() {
        ModConfigSpec.Builder client = new ModConfigSpec.Builder();
        HudConfig.init(client);//gui相关的config
        return client.build();
    }
}