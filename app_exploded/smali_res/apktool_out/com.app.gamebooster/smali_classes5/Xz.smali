.class public final LXz;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lfh0;

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:LwB;

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Lfh0;IILwB;II)V
    .locals 0

    iput-object p1, p0, LXz;->i:Lfh0;

    iput p2, p0, LXz;->j:I

    iput p3, p0, LXz;->k:I

    iput-object p4, p0, LXz;->l:LwB;

    iput p6, p0, LXz;->m:I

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

    const/16 v5, 0xc01

    iget v6, p0, LXz;->m:I

    iget-object v0, p0, LXz;->i:Lfh0;

    iget v1, p0, LXz;->j:I

    iget v2, p0, LXz;->k:I

    iget-object v3, p0, LXz;->l:LwB;

    invoke-static/range {v0 .. v6}, LLV1;->c(Lfh0;IILwB;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
