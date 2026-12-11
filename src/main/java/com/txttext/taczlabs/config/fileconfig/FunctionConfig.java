//package com.txttext.taczlabs.config.fileconfig;
//
//import net.neoforged.neoforge.common.ModConfigSpec;
//
//public class FunctionConfig {
//    public static ModConfigSpec.BooleanValue ENABLE_SPRINTING_SHOOT;//启用跑射
//
//    public static void init(ModConfigSpec.Builder builder) {
//        builder.push("FUNCTION");
//        ENABLE_SPRINTING_SHOOT = builder
//                .comment("Trying shoot during sprinting will stop sprint and shoot instead of no effect.")
//                .define("FIX Sprinting Shoot", true);
//        builder.pop();
//    }
//}