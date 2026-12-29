.class public final Lac;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lh11;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:Lp7;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Lkotlin/jvm/functions/Function1;

.field public final synthetic o:LwB;

.field public final synthetic p:I

.field public final synthetic q:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lh11;Lkotlin/jvm/functions/Function1;Lp7;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LwB;II)V
    .locals 0

    iput-object p1, p0, Lac;->i:Ljava/lang/Object;

    iput-object p2, p0, Lac;->j:Lh11;

    iput-object p3, p0, Lac;->k:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lac;->l:Lp7;

    iput-object p5, p0, Lac;->m:Ljava/lang/String;

    iput-object p6, p0, Lac;->n:Lkotlin/jvm/functions/Function1;

    iput-object p7, p0, Lac;->o:LwB;

    iput p8, p0, Lac;->p:I

    iput p9, p0, Lac;->q:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lac;->p:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget v9, p0, Lac;->q:I

    iget-object v0, p0, Lac;->i:Ljava/lang/Object;

    iget-object v1, p0, Lac;->j:Lh11;

    iget-object v2, p0, Lac;->k:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lac;->l:Lp7;

    iget-object v4, p0, Lac;->m:Ljava/lang/String;

    iget-object v5, p0, Lac;->n:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Lac;->o:LwB;

    invoke-static/range {v0 .. v9}, Lfc;->b(Ljava/lang/Object;Lh11;Lkotlin/jvm/functions/Function1;Lp7;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LwB;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
