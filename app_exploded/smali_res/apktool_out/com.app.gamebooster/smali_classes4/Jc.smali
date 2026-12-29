.class public final LJc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lde2;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:Lh11;

.field public final synthetic l:Lo10;

.field public final synthetic m:LP30;

.field public final synthetic n:Lkotlin/jvm/functions/Function2;

.field public final synthetic o:LwB;

.field public final synthetic p:I


# direct methods
.method public constructor <init>(Lde2;Lkotlin/jvm/functions/Function1;Lh11;Lo10;LP30;Lkotlin/jvm/functions/Function2;LwB;I)V
    .locals 0

    iput-object p1, p0, LJc;->i:Lde2;

    iput-object p2, p0, LJc;->j:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, LJc;->k:Lh11;

    iput-object p4, p0, LJc;->l:Lo10;

    iput-object p5, p0, LJc;->m:LP30;

    iput-object p6, p0, LJc;->n:Lkotlin/jvm/functions/Function2;

    iput-object p7, p0, LJc;->o:LwB;

    iput p8, p0, LJc;->p:I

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

    iget p1, p0, LJc;->p:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v0, p0, LJc;->i:Lde2;

    iget-object v1, p0, LJc;->j:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, LJc;->k:Lh11;

    iget-object v3, p0, LJc;->l:Lo10;

    iget-object v4, p0, LJc;->m:LP30;

    iget-object v5, p0, LJc;->n:Lkotlin/jvm/functions/Function2;

    iget-object v6, p0, LJc;->o:LwB;

    invoke-static/range {v0 .. v8}, Lsh0;->a(Lde2;Lkotlin/jvm/functions/Function1;Lh11;Lo10;LP30;Lkotlin/jvm/functions/Function2;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
