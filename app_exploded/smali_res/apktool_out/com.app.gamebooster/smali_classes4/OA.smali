.class public final LOA;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnJ1;


# static fields
.field public static final b:LOA;

.field public static final c:LOA;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LOA;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LOA;-><init>(I)V

    sput-object v0, LOA;->b:LOA;

    new-instance v0, LOA;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LOA;-><init>(I)V

    sput-object v0, LOA;->c:LOA;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LOA;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LfC;)LcJ1;
    .locals 4

    iget v0, p0, LOA;->a:I

    packed-switch v0, :pswitch_data_0

    const v0, -0x61250617

    invoke-virtual {p1, v0}, LfC;->Y(I)V

    sget-wide v0, Lzz;->b:J

    invoke-static {v0, v1}, LyB2;->O(J)F

    move-result v0

    float-to-double v0, v0

    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    cmpl-double v0, v0, v2

    if-lez v0, :cond_0

    sget-object v0, LoJ1;->b:LcJ1;

    goto :goto_0

    :cond_0
    sget-object v0, LoJ1;->c:LcJ1;

    :goto_0
    const/4 v1, 0x0

    invoke-virtual {p1, v1}, LfC;->p(Z)V

    return-object v0

    :pswitch_0
    const v0, -0x1157ee36

    invoke-virtual {p1, v0}, LfC;->Y(I)V

    sget-object v0, Lpe0;->e:LcJ1;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, LfC;->p(Z)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(LfC;)J
    .locals 3

    iget v0, p0, LOA;->a:I

    packed-switch v0, :pswitch_data_0

    const v0, 0x79b8960e

    invoke-virtual {p1, v0}, LfC;->Y(I)V

    sget-wide v0, Lzz;->b:J

    invoke-static {v0, v1}, LyB2;->O(J)F

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, LfC;->p(Z)V

    return-wide v0

    :pswitch_0
    const v0, -0x6df157d1

    invoke-virtual {p1, v0}, LfC;->Y(I)V

    sget-object v0, LIE;->a:LYC;

    invoke-virtual {p1, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lzz;

    iget-wide v0, v0, Lzz;->a:J

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, LfC;->p(Z)V

    return-wide v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
