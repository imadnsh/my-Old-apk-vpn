.class public final Ln42;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Z

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:Lh11;

.field public final synthetic l:Z

.field public final synthetic m:Lk42;

.field public final synthetic n:I


# direct methods
.method public constructor <init>(ZLkotlin/jvm/functions/Function1;Lh11;ZLk42;I)V
    .locals 0

    iput-boolean p1, p0, Ln42;->i:Z

    iput-object p2, p0, Ln42;->j:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Ln42;->k:Lh11;

    iput-boolean p4, p0, Ln42;->l:Z

    iput-object p5, p0, Ln42;->m:Lk42;

    iput p6, p0, Ln42;->n:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Ln42;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-boolean v0, p0, Ln42;->i:Z

    iget-object v1, p0, Ln42;->j:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Ln42;->k:Lh11;

    iget-boolean v3, p0, Ln42;->l:Z

    iget-object v4, p0, Ln42;->m:Lk42;

    invoke-static/range {v0 .. v6}, Lp42;->a(ZLkotlin/jvm/functions/Function1;Lh11;ZLk42;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
