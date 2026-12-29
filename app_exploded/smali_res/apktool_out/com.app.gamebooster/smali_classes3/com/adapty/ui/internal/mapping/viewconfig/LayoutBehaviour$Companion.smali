.class public final Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour$Companion;",
        "",
        "()V",
        "from",
        "Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;",
        "value",
        "",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final from(Ljava/lang/String;)Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;
    .locals 3

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "default"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;->DEFAULT:Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;

    return-object p1

    :sswitch_1
    const-string v0, "hero"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;->HERO:Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;

    return-object p1

    :sswitch_2
    const-string v0, "flat"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;->FLAT:Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;

    return-object p1

    :sswitch_3
    const-string v0, "transparent"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;->TRANSPARENT:Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;

    return-object p1

    :cond_0
    :goto_0
    const-string v0, "Unsupported layout_behaviour: "

    invoke-static {v0, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {v2, p1, v0, v1, v2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p1

    throw p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x66e3a2ae -> :sswitch_3
        0x2fff79 -> :sswitch_2
        0x30cffa -> :sswitch_1
        0x5c13d641 -> :sswitch_0
    .end sparse-switch
.end method
