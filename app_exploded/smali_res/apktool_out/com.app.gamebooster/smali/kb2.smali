.class public final Lkb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:LF7;

.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Lh11;LF7;IZI)V
    .locals 0

    iput-object p1, p0, Lkb2;->i:Lh11;

    iput-object p2, p0, Lkb2;->j:LF7;

    iput p3, p0, Lkb2;->k:I

    iput-boolean p4, p0, Lkb2;->l:Z

    iput p5, p0, Lkb2;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Lkb2;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v0, p0, Lkb2;->i:Lh11;

    iget-object v1, p0, Lkb2;->j:LF7;

    iget v2, p0, Lkb2;->k:I

    iget-boolean v3, p0, Lkb2;->l:Z

    invoke-static/range {v0 .. v5}, Lvb2;->m(Lh11;LF7;IZLXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
