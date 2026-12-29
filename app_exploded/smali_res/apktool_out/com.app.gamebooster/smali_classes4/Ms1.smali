.class public final LMs1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:J

.field public final synthetic k:F

.field public final synthetic l:J

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Lh11;JFJII)V
    .locals 0

    iput-object p1, p0, LMs1;->i:Lh11;

    iput-wide p2, p0, LMs1;->j:J

    iput p4, p0, LMs1;->k:F

    iput-wide p5, p0, LMs1;->l:J

    iput p7, p0, LMs1;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    const/4 p1, 0x7

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v0, p0, LMs1;->i:Lh11;

    iget-wide v1, p0, LMs1;->j:J

    iget v3, p0, LMs1;->k:F

    iget-wide v4, p0, LMs1;->l:J

    iget v6, p0, LMs1;->m:I

    invoke-static/range {v0 .. v8}, LNs1;->a(Lh11;JFJILXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
