.class public final Loi2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:Loi2;

.field public static final b:Low0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Loi2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Loi2;->a:Loi2;

    const-string v0, "kotlin.ULong"

    sget-object v1, LQT0;->a:LQT0;

    invoke-static {v1, v0}, LQF0;->a(LyF0;Ljava/lang/String;)Low0;

    move-result-object v0

    sput-object v0, Loi2;->b:Low0;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 2

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Loi2;->b:Low0;

    invoke-interface {p1, v0}, LGM;->k(LAQ1;)LGM;

    move-result-object p1

    invoke-interface {p1}, LGM;->m()J

    move-result-wide v0

    new-instance p1, Lki2;

    invoke-direct {p1, v0, v1}, Lki2;-><init>(J)V

    return-object p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Loi2;->b:Low0;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 2

    check-cast p2, Lki2;

    iget-wide v0, p2, Lki2;->a:J

    const-string p2, "encoder"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, Loi2;->b:Low0;

    invoke-interface {p1, p2}, LI00;->i(LAQ1;)LI00;

    move-result-object p1

    invoke-interface {p1, v0, v1}, LI00;->r(J)V

    return-void
.end method
