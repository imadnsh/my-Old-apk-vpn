.class public final Lcom/ironsource/f8$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/f8;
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
    invoke-direct {p0}, Lcom/ironsource/f8$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/g8;
    .locals 1

    new-instance v0, Lcom/ironsource/g8;

    invoke-direct {v0}, Lcom/ironsource/g8;-><init>()V

    return-object v0
.end method
