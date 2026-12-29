.class public final synthetic LHD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:Landroid/graphics/Bitmap;

.field public final synthetic e:LNs2;


# direct methods
.method public synthetic constructor <init>(FFFLandroid/graphics/Bitmap;LNs2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LHD1;->a:F

    iput p2, p0, LHD1;->b:F

    iput p3, p0, LHD1;->c:F

    iput-object p4, p0, LHD1;->d:Landroid/graphics/Bitmap;

    iput-object p5, p0, LHD1;->e:LNs2;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-eq v0, v2, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    and-int/2addr p2, v1

    move-object v6, p1

    check-cast v6, LfC;

    invoke-virtual {v6, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_1

    int-to-float p1, v2

    iget p2, p0, LHD1;->b:F

    mul-float/2addr p2, p1

    iget p1, p0, LHD1;->a:F

    sub-float/2addr p1, p2

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object p1

    new-instance p2, LCa;

    const v0, 0x7f080298

    invoke-direct {p2, v0}, LCa;-><init>(I)V

    invoke-static {p1, p2}, LH02;->h(Lfh0;LCa;)Lfh0;

    move-result-object v3

    new-instance p1, LED1;

    iget p2, p0, LHD1;->c:F

    iget-object v0, p0, LHD1;->d:Landroid/graphics/Bitmap;

    iget-object v1, p0, LHD1;->e:LNs2;

    invoke-direct {p1, p2, v0, v1}, LED1;-><init>(FLandroid/graphics/Bitmap;LNs2;)V

    const p2, 0xaf3f49f

    invoke-static {p2, p1, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    const/16 v7, 0x180

    const/4 v8, 0x0

    sget-object v4, Lo7;->f:Lo7;

    invoke-static/range {v3 .. v8}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_1

    :cond_1
    invoke-virtual {v6}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
