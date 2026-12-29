.class public final LzV;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:LzV;

.field public static final b:LVr1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LzV;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LzV;->a:LzV;

    new-instance v0, LVr1;

    const-string v1, "kotlin.Double"

    sget-object v2, LQr1;->i:LQr1;

    invoke-direct {v0, v1, v2}, LVr1;-><init>(Ljava/lang/String;LRr1;)V

    sput-object v0, LzV;->b:LVr1;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 2

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LGM;->s()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, LzV;->b:LVr1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    const-string p2, "encoder"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, v0, v1}, LI00;->f(D)V

    return-void
.end method
