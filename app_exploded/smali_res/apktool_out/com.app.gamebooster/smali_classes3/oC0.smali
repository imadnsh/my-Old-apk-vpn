.class public final LoC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:LoC0;

.field public static final b:LCQ1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LoC0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LoC0;->a:LoC0;

    sget-object v0, LQr1;->n:LQr1;

    const/4 v1, 0x0

    new-array v1, v1, [LAQ1;

    const-string v2, "kotlinx.serialization.json.JsonPrimitive"

    invoke-static {v2, v0, v1}, LGz0;->E(Ljava/lang/String;LQF0;[LAQ1;)LCQ1;

    move-result-object v0

    sput-object v0, LoC0;->b:LCQ1;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 3

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->n(LGM;)LJB0;

    move-result-object p1

    invoke-interface {p1}, LJB0;->g()LOB0;

    move-result-object p1

    instance-of v0, p1, LkC0;

    if-eqz v0, :cond_0

    check-cast p1, LkC0;

    return-object p1

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unexpected JSON element, expected JsonPrimitive, had "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-static {v2, v1, v0}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, -0x1

    invoke-static {p1, v0, v1}, Lfk0;->f(Ljava/lang/CharSequence;Ljava/lang/String;I)Lkotlinx/serialization/json/internal/JsonDecodingException;

    move-result-object p1

    throw p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, LoC0;->b:LCQ1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, LkC0;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->o(LI00;)LVB0;

    instance-of v0, p2, LbC0;

    if-eqz v0, :cond_0

    sget-object p2, LdC0;->a:LdC0;

    sget-object v0, LbC0;->INSTANCE:LbC0;

    invoke-interface {p1, p2, v0}, LI00;->v(LyF0;Ljava/lang/Object;)V

    return-void

    :cond_0
    sget-object v0, LZB0;->a:LZB0;

    check-cast p2, LYB0;

    invoke-interface {p1, v0, p2}, LI00;->v(LyF0;Ljava/lang/Object;)V

    return-void
.end method
