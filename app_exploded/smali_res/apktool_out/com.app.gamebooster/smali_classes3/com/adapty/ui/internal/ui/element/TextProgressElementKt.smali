.class public final Lcom/adapty/ui/internal/ui/element/TextProgressElementKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0004"
    }
    d2 = {
        "DEFAULT_PERCENT_CONVERTER",
        "Lcom/adapty/ui/internal/text/ConverterSpec;",
        "PERCENT_TAG",
        "",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final DEFAULT_PERCENT_CONVERTER:Lcom/adapty/ui/internal/text/ConverterSpec;

.field public static final PERCENT_TAG:Ljava/lang/String; = "PERCENT"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/adapty/ui/internal/text/ConverterSpec;

    const-string v1, "format"

    const-string v2, "%d"

    invoke-static {v1, v2}, LLz;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v1

    const-string v2, "percent"

    invoke-direct {v0, v2, v1}, Lcom/adapty/ui/internal/text/ConverterSpec;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextProgressElementKt;->DEFAULT_PERCENT_CONVERTER:Lcom/adapty/ui/internal/text/ConverterSpec;

    return-void
.end method

.method public static final synthetic access$getDEFAULT_PERCENT_CONVERTER$p()Lcom/adapty/ui/internal/text/ConverterSpec;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/ui/element/TextProgressElementKt;->DEFAULT_PERCENT_CONVERTER:Lcom/adapty/ui/internal/text/ConverterSpec;

    return-object v0
.end method
