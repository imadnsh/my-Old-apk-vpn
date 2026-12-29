.class public final Lsb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Z

.field public final synthetic j:LSJ1;

.field public final synthetic k:Lte0;

.field public final synthetic l:LXa2;

.field public final synthetic m:LwB;

.field public final synthetic n:I


# direct methods
.method public constructor <init>(ZLSJ1;Lte0;LXa2;LwB;I)V
    .locals 0

    iput-boolean p1, p0, Lsb2;->i:Z

    iput-object p2, p0, Lsb2;->j:LSJ1;

    iput-object p3, p0, Lsb2;->k:Lte0;

    iput-object p4, p0, Lsb2;->l:LXa2;

    iput-object p5, p0, Lsb2;->m:LwB;

    iput p6, p0, Lsb2;->n:I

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

    iget p1, p0, Lsb2;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-boolean v0, p0, Lsb2;->i:Z

    iget-object v1, p0, Lsb2;->j:LSJ1;

    iget-object v2, p0, Lsb2;->k:Lte0;

    iget-object v3, p0, Lsb2;->l:LXa2;

    iget-object v4, p0, Lsb2;->m:LwB;

    invoke-static/range {v0 .. v6}, Lvb2;->h(ZLSJ1;Lte0;LXa2;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
