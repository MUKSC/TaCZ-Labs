package com.txttext.taczlabs;

import com.txttext.taczlabs.config.ClientConfig;
import com.txttext.taczlabs.config.clothconfig.ClothConfig;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
//import com.txttext.taczlabs.event.shoot.PlayerFireHandler;

// 这里的值应与 META-INF/neoforge.mods.toml 文件中的条目相匹配
@Mod(TaCZLabs.MODID)
public class TaCZLabs {
    public static final String MODID = "taczlabs";

    @SuppressWarnings("all")//弃用警告你够了，用新写法旧版forge会崩溃
    public TaCZLabs(IEventBus modEventBus, ModContainer modContainer){
        if (FMLEnvironment.dist == Dist.CLIENT){
            modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.init());
        }
//        if(FMLEnvironment.dist == Dist.CLIENT) {
//            IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
//            MinecraftForge.EVENT_BUS.register(this);//注册server与其他要监听的游戏事件
//            //MinecraftForge.EVENT_BUS.register(new CrosshairRegister());
//            //ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, CommonConfig.init());
//            //ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, ServerConfig.init());
//        }
    }

    //可以使用 EventBusSubscriber 自动注册类中注解为 @SubscribeEvent 的所有静态方法
    @Mod(value = MODID, dist = Dist.CLIENT)
    public static class ClientModEvents {
        public ClientModEvents(ModContainer container) {
            //PlayerFireHandler.register();//注册监听的开火事件
            ClothConfig.register(container);//注册配置页面
        }
    }
}