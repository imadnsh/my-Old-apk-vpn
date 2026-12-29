.class public final LTB0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:LTB0;

.field public static final b:LCQ1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LTB0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LTB0;->a:LTB0;

    sget-object v0, Lfq1;->g:Lfq1;

    const/4 v1, 0x0

    new-array v1, v1, [LAQ1;

    new-instance v2, LSB0;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, LSB0;-><init>(I)V

    const-string v3, "kotlinx.serialization.json.JsonElement"

    invoke-static {v3, v0, v1, v2}, LGz0;->D(Ljava/lang/String;LQF0;[LAQ1;Lkotlin/jvm/functions/Function1;)LCQ1;

    move-result-object v0

    sput-object v0, LTB0;->b:LCQ1;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 1

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->n(LGM;)LJB0;

    move-result-object p1

    invoke-interface {p1}, LJB0;->g()LOB0;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, LTB0;->b:LCQ1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, LOB0;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->o(LI00;)LVB0;

    instance-of v0, p2, LkC0;

    if-eqz v0, :cond_0

    sget-object v0, LoC0;->a:LoC0;

    invoke-interface {p1, v0, p2}, LI00;->v(LyF0;Ljava/lang/Object;)V

    return-void

    :cond_0
    instance-of v0, p2, LfC0;

    if-eqz v0, :cond_1

    sget-object v0, LiC0;->a:LiC0;

    invoke-interface {p1, v0, p2}, LI00;->v(LyF0;Ljava/lang/Object;)V

    return-void

    :cond_1
    instance-of v0, p2, LyB0;

    if-eqz v0, :cond_2

    sget-object v0, LBB0;->a:LBB0;

    invoke-interface {p1, v0, p2}, LI00;->v(LyF0;Ljava/lang/Object;)V

    return-void

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method
