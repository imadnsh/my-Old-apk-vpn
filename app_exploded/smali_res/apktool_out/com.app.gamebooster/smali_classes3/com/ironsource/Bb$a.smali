.class public final Lcom/ironsource/Bb$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/Bb;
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
    invoke-direct {p0}, Lcom/ironsource/Bb$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/Bb;
    .locals 1

    .line 1
    invoke-static {}, Lcom/ironsource/Bb;->a()Lcom/ironsource/Bb;

    move-result-object v0

    return-object v0
.end method

.method public final a(Lcom/ironsource/Bb;)V
    .locals 1

    const-string v0, "testInstance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lcom/ironsource/Bb;->a(Lcom/ironsource/Bb;)V

    return-void
.end method
