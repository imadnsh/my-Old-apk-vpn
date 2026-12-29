.class public final LBB0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:LBB0;

.field public static final b:LAB0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LBB0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LBB0;->a:LBB0;

    sget-object v0, LAB0;->b:LAB0;

    sput-object v0, LBB0;->b:LAB0;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 2

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->n(LGM;)LJB0;

    new-instance v0, LyB0;

    sget-object v1, LTB0;->a:LTB0;

    invoke-static {v1}, Lbz0;->a(LyF0;)LUh;

    move-result-object v1

    invoke-virtual {v1, p1}, Lm0;->deserialize(LGM;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-direct {v0, p1}, LyB0;-><init>(Ljava/util/List;)V

    return-object v0
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, LBB0;->b:LAB0;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, LyB0;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->o(LI00;)LVB0;

    sget-object v0, LTB0;->a:LTB0;

    invoke-static {v0}, Lbz0;->a(LyF0;)LUh;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lqz;->serialize(LI00;Ljava/lang/Object;)V

    return-void
.end method
