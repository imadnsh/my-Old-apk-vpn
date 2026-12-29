.class public final Lwa;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lzq1;

.field public final synthetic j:Lte0;

.field public final synthetic k:LAq1;

.field public final synthetic l:LwB;

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public constructor <init>(Lzq1;Lte0;LAq1;LwB;II)V
    .locals 0

    iput-object p1, p0, Lwa;->i:Lzq1;

    iput-object p2, p0, Lwa;->j:Lte0;

    iput-object p3, p0, Lwa;->k:LAq1;

    iput-object p4, p0, Lwa;->l:LwB;

    iput p5, p0, Lwa;->m:I

    iput p6, p0, Lwa;->n:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lwa;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget v6, p0, Lwa;->n:I

    iget-object v0, p0, Lwa;->i:Lzq1;

    iget-object v1, p0, Lwa;->j:Lte0;

    iget-object v2, p0, Lwa;->k:LAq1;

    iget-object v3, p0, Lwa;->l:LwB;

    invoke-static/range {v0 .. v6}, Lya;->a(Lzq1;Lte0;LAq1;LwB;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
