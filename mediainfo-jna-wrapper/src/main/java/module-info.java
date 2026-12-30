module com.amilesend.mediainfo {
    requires static lombok;
    requires transitive org.slf4j;
    requires com.sun.jna;

    exports com.amilesend.mediainfo;
    exports com.amilesend.mediainfo.lib;
    exports com.amilesend.mediainfo.type;
    exports com.amilesend.mediainfo.util;
}