.class public final synthetic LMa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:LBn2;

.field public final synthetic b:J

.field public final synthetic c:Z

.field public final synthetic d:Lh11;

.field public final synthetic e:Lwd1;


# direct methods
.method public synthetic constructor <init>(LBn2;JZLh11;Lwd1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMa;->a:LBn2;

    iput-wide p2, p0, LMa;->b:J

    iput-boolean p4, p0, LMa;->c:Z

    iput-object p5, p0, LMa;->d:Lh11;

    iput-object p6, p0, LMa;->e:Lwd1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_1

    sget-object p2, LTC;->s:LD02;

    iget-object v0, p0, LMa;->a:LBn2;

    invoke-virtual {p2, v0}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object p2

    new-instance v0, LOa;

    iget-wide v1, p0, LMa;->b:J

    iget-boolean v3, p0, LMa;->c:Z

    iget-object v4, p0, LMa;->d:Lh11;

    iget-object v5, p0, LMa;->e:Lwd1;

    invoke-direct/range {v0 .. v5}, LOa;-><init>(JZLh11;Lwd1;)V

    const v1, 0x4b1ac501    # 1.0142977E7f

    invoke-static {v1, v0, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v1, 0x38

    invoke-static {p2, v0, p1, v1}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
