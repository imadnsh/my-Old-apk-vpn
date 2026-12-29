.class public final Loc1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final i:Loc1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Loc1;

    invoke-direct {v0}, Loc1;-><init>()V

    sput-object v0, Loc1;->i:Loc1;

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

    move-object v1, v0

    check-cast v1, LgT;

    invoke-virtual {v1}, LgT;->a()Llm0;

    move-result-object v2

    sget-object v3, Llm0;->Fire:Llm0;

    const-class v4, LWl0;

    if-ne v2, v3, :cond_0

    new-instance v0, Lpv1;

    invoke-interface {p1, v4}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LWl0;

    invoke-direct {v0, p1}, Lpv1;-><init>(LWl0;)V

    return-object v0

    :cond_0
    invoke-virtual {v1}, LgT;->a()Llm0;

    move-result-object v1

    sget-object v2, Llm0;->Android:Llm0;

    if-ne v1, v2, :cond_1

    :try_start_0
    sget-object v1, Lcom/google/firebase/messaging/FirebaseMessaging;->INSTANCE_ID_SCOPE:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance v1, Luv1;

    const-class v2, LpD;

    invoke-interface {p1, v2}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LpD;

    invoke-interface {p1, v4}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LWl0;

    const-class v4, Lci0;

    invoke-interface {p1, v4}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lci0;

    invoke-direct {v1, v2, v3, p1, v0}, Luv1;-><init>(LpD;LWl0;Lci0;Lnm0;)V

    return-object v1

    :catch_0
    new-instance p1, Lzv1;

    invoke-direct {p1}, Lzv1;-><init>()V

    return-object p1

    :cond_1
    new-instance v1, Lvv1;

    invoke-interface {p1, v4}, LYo0;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LWl0;

    invoke-direct {v1, v0, p1}, Lvv1;-><init>(Lnm0;LWl0;)V

    return-object v1
.end method
