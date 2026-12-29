.class public final Lcom/ironsource/rh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/q4;


# static fields
.field static final synthetic c:[LqF0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LqF0;"
        }
    .end annotation
.end field


# instance fields
.field private a:Landroid/content/Context;

.field private final b:LjD1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LL31;

    const-class v1, Lcom/ironsource/rh;

    const-string v2, "activity"

    const-string v3, "getActivity()Landroid/app/Activity;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->f(LL31;)LIE0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, Lcom/ironsource/rh;->c:[LqF0;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/ironsource/rh;->a:Landroid/content/Context;

    invoke-static {p1}, Lcom/ironsource/q7;->a(Ljava/lang/Object;)LjD1;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/rh;->b:LjD1;

    return-void
.end method


# virtual methods
.method public a()Landroid/app/Activity;
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/ironsource/rh;->b:LjD1;

    sget-object v1, Lcom/ironsource/rh;->c:[LqF0;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1}, LhD1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    return-object v0
.end method

.method public a(Landroid/app/Activity;)V
    .locals 3

    .line 3
    iget-object v0, p0, Lcom/ironsource/rh;->b:LjD1;

    sget-object v1, Lcom/ironsource/rh;->c:[LqF0;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1, p1}, LjD1;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public a(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ironsource/rh;->a:Landroid/content/Context;

    return-void
.end method

.method public b()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/rh;->a:Landroid/content/Context;

    return-object v0
.end method
