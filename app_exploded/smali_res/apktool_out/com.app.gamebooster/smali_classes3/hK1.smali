.class public final LhK1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lfh0;

.field public final synthetic j:I

.field public final synthetic k:LwB;

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lfh0;ILwB;II)V
    .locals 0

    iput-object p1, p0, LhK1;->i:Lfh0;

    iput p2, p0, LhK1;->j:I

    iput-object p3, p0, LhK1;->k:LwB;

    iput p5, p0, LhK1;->l:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v3, p1

    check-cast v3, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    const/16 v4, 0xc01

    iget v5, p0, LhK1;->l:I

    iget-object v0, p0, LhK1;->i:Lfh0;

    iget v1, p0, LhK1;->j:I

    iget-object v2, p0, LhK1;->k:LwB;

    invoke-static/range {v0 .. v5}, Ls81;->f(Lfh0;ILwB;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
