.class public final Lcom/ironsource/k5$b;
.super Lcom/ironsource/k5;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/k5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final b:Lcom/ironsource/k5$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ironsource/k5$b;

    invoke-direct {v0}, Lcom/ironsource/k5$b;-><init>()V

    sput-object v0, Lcom/ironsource/k5$b;->b:Lcom/ironsource/k5$b;

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    const-string v0, "show_flow"

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lcom/ironsource/k5;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method
