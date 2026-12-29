.class public final LmL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:F

.field public final synthetic m:LwB;

.field public final synthetic n:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;JJFLwB;I)V
    .locals 0

    iput-object p1, p0, LmL;->i:Lkotlin/jvm/functions/Function2;

    iput-wide p2, p0, LmL;->j:J

    iput-wide p4, p0, LmL;->k:J

    iput p6, p0, LmL;->l:F

    iput-object p7, p0, LmL;->m:LwB;

    iput p8, p0, LmL;->n:I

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

    iget p1, p0, LmL;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v0, p0, LmL;->i:Lkotlin/jvm/functions/Function2;

    iget-wide v1, p0, LmL;->j:J

    iget-wide v3, p0, LmL;->k:J

    iget v5, p0, LmL;->l:F

    iget-object v6, p0, LmL;->m:LwB;

    invoke-static/range {v0 .. v8}, LNL;->c(Lkotlin/jvm/functions/Function2;JJFLwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
