.class public final synthetic Lle1;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements LHe0;


# static fields
.field public static final b:Lle1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lle1;

    const-string v4, "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V"

    const/4 v5, 0x0

    const/4 v1, 0x3

    const-class v2, Lme1;

    const-string v3, "register"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, Lle1;->b:Lle1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lme1;

    check-cast p2, LiP1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p3, Lc01;

    const/16 v0, 0xc

    invoke-direct {p3, v0, p2, p1}, Lc01;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const-string p1, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"

    invoke-static {p2, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LhP1;

    iget-object p1, p2, LhP1;->a:LHG;

    invoke-static {p1}, LFB1;->f0(LHG;)LCQ;

    move-result-object v0

    const-wide/16 v1, 0x12c

    invoke-interface {v0, v1, v2, p3, p1}, LCQ;->M(JLjava/lang/Runnable;LHG;)LRU;

    move-result-object p1

    iput-object p1, p2, LhP1;->c:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
