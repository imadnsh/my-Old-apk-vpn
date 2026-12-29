.class public final Lnc1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final i:Lnc1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lnc1;

    invoke-direct {v0}, Lnc1;-><init>()V

    sput-object v0, Lnc1;->i:Lnc1;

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
    .locals 4

    check-cast p1, LYo0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lg80;->f:Lg80$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    const-class v0, Lcom/google/firebase/analytics/FirebaseAnalytics;

    sput-object v0, Lg80;->g:Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance v0, Lg80;

    const-class v1, LWl0;

    invoke-interface {p1, v1}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWl0;

    const-class v2, LpD;

    invoke-interface {p1, v2}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LpD;

    const-class v3, Lkp0;

    invoke-interface {p1, v3}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkp0;

    invoke-direct {v0, v1, v2, p1}, Lg80;-><init>(LWl0;LpD;Lkp0;)V

    return-object v0

    :catch_0
    new-instance p1, LQ81;

    invoke-direct {p1}, LQ81;-><init>()V

    return-object p1
.end method
