.class public final LdC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:LdC0;

.field public static final b:LCQ1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LdC0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LdC0;->a:LdC0;

    sget-object v0, LFQ1;->g:LFQ1;

    const/4 v1, 0x0

    new-array v1, v1, [LAQ1;

    const-string v2, "kotlinx.serialization.json.JsonNull"

    invoke-static {v2, v0, v1}, LGz0;->E(Ljava/lang/String;LQF0;[LAQ1;)LCQ1;

    move-result-object v0

    sput-object v0, LdC0;->b:LCQ1;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 1

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->n(LGM;)LJB0;

    invoke-interface {p1}, LGM;->C()Z

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, LbC0;->INSTANCE:LbC0;

    return-object p1

    :cond_0
    new-instance p1, Lkotlinx/serialization/json/internal/JsonDecodingException;

    const-string v0, "Expected \'null\' literal"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, LdC0;->b:LCQ1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, LbC0;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->o(LI00;)LVB0;

    invoke-interface {p1}, LI00;->u()V

    return-void
.end method
