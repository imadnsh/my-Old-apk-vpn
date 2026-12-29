.class public final Lre1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lre1;

.field public static final b:Lv42;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lre1;

    invoke-direct {v0}, Lre1;-><init>()V

    sput-object v0, Lre1;->a:Lre1;

    sget-object v0, Lre1$a;->i:Lre1$a;

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, Lre1;->b:Lv42;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a()LJm0;
    .locals 3

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LKe1;

    invoke-direct {v1, v0}, LKe1;-><init>(LJe1;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJe1;->h(Ljava/lang/String;)V

    invoke-virtual {v1}, LKe1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJm0;

    return-object v0
.end method

.method public static final b()Lbn0;
    .locals 3

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LOe1;

    invoke-direct {v1, v0}, LOe1;-><init>(LJe1;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJe1;->h(Ljava/lang/String;)V

    invoke-virtual {v1}, LOe1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lbn0;

    return-object v0
.end method

.method public static final c()LUn0;
    .locals 3

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LRe1;

    invoke-direct {v1, v0}, LRe1;-><init>(LJe1;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJe1;->h(Ljava/lang/String;)V

    invoke-virtual {v1}, LRe1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUn0;

    return-object v0
.end method

.method public static d()LWn0;
    .locals 1

    sget-object v0, Lre1;->b:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LWn0;

    return-object v0
.end method

.method public static e()LYo0;
    .locals 2

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.onesignal.common.services.IServiceProvider"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LYo0;

    return-object v0
.end method

.method public static final f()Lap0;
    .locals 3

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LSe1;

    invoke-direct {v1, v0}, LSe1;-><init>(LJe1;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJe1;->h(Ljava/lang/String;)V

    invoke-virtual {v1}, LSe1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lap0;

    return-object v0
.end method

.method public static final g()Lop0;
    .locals 3

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LTe1;

    invoke-direct {v1, v0}, LTe1;-><init>(LJe1;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJe1;->h(Ljava/lang/String;)V

    invoke-virtual {v1}, LTe1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lop0;

    return-object v0
.end method

.method public static final h(Landroid/content/Context;LAF;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lre1;->a:Lre1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lre1;->d()LWn0;

    move-result-object v0

    check-cast v0, LJe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LfS0;->DEBUG:LfS0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "initWithContext(context: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v4, 0x29

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", appId: null)"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    sget-object v1, LAe1;->a:LAe1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LAe1;->d()V

    sget-object v1, LAe1;->b:LAe1$b;

    iget-object v1, v1, LAe1$b;->d:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LKG;

    new-instance v2, LNe1;

    const/4 v3, 0x0

    invoke-direct {v2, v0, p0, v3, v3}, LNe1;-><init>(LJe1;Landroid/content/Context;Ljava/lang/String;LyF;)V

    invoke-static {v1, v2, p1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
