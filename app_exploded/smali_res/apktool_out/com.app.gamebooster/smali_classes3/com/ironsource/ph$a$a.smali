.class public final Lcom/ironsource/ph$a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/ph$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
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
    invoke-direct {p0}, Lcom/ironsource/ph$a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(ZLcom/ironsource/ih;)Lcom/ironsource/ph;
    .locals 1

    const-string v0, "waterfallOperations"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    new-instance p1, Lcom/ironsource/nh;

    invoke-direct {p1, p2}, Lcom/ironsource/nh;-><init>(Lcom/ironsource/ih;)V

    return-object p1

    :cond_0
    new-instance p1, Lcom/ironsource/mh;

    invoke-direct {p1, p2}, Lcom/ironsource/mh;-><init>(Lcom/ironsource/ih;)V

    return-object p1
.end method
