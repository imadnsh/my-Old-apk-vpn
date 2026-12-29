.class public final LbR0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final i:LbR0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LbR0;

    invoke-direct {v0}, LbR0;-><init>()V

    sput-object v0, LbR0;->i:LbR0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, LYo0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-class v0, Lnm0;

    invoke-interface {p1, v0}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lnm0;

    check-cast v0, LgT;

    invoke-virtual {v0}, LgT;->a()Llm0;

    move-result-object v1

    sget-object v2, Llm0;->Android:Llm0;

    const-class v3, LWl0;

    const/4 v4, 0x0

    if-ne v1, v2, :cond_0

    sget-object v1, LnR0;->a:LnR0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    sget-object v1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    const-class v2, Lcom/google/android/gms/location/LocationListener;

    invoke-virtual {v1, v2}, Lcom/onesignal/common/AndroidUtils;->opaqueHasClass(Ljava/lang/Class;)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move v1, v4

    :goto_0
    if-eqz v1, :cond_0

    new-instance v0, LQh0;

    invoke-interface {p1, v3}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWl0;

    const-class v2, Lum0;

    invoke-interface {p1, v2}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lum0;

    invoke-direct {v0, v1, p1}, LQh0;-><init>(LWl0;Lum0;)V

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, LgT;->a()Llm0;

    move-result-object v0

    sget-object v1, Llm0;->Huawei:Llm0;

    if-ne v0, v1, :cond_1

    const/4 v4, 0x1

    :cond_1
    if-eqz v4, :cond_2

    sget-object v0, LnR0;->a:LnR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LnR0;->a()Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, LOk0;

    invoke-interface {p1, v3}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LWl0;

    invoke-direct {v0, p1}, LOk0;-><init>(LWl0;)V

    goto :goto_1

    :cond_2
    new-instance v0, Lsc1;

    invoke-direct {v0}, Lsc1;-><init>()V

    :goto_1
    return-object v0
.end method
