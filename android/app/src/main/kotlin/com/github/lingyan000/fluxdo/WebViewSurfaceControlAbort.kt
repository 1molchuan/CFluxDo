package com.github.lingyan000.fluxdo

// tombstone 还包含加载的库和其他线程；仅出现 WebView 或 SurfaceControl 不足以判定。
// 同时要求命中断言、对应的系统调用和 Chromium WebView 库，不限制 GPU 厂商。
internal fun isWebViewSurfaceControlAbort(trace: String): Boolean =
    trace.contains("nullptr passed as aSurfaceControl argument") &&
        trace.contains("ASurfaceTransactionStats_getPreviousReleaseFenceFd") &&
        trace.contains("libwebviewchromium.so")
