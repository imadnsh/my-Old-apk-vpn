.class public final Lgb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LF7;

.field public final synthetic j:LXa2;

.field public final synthetic k:Z

.field public final synthetic l:I


# direct methods
.method public constructor <init>(LF7;LXa2;ZI)V
    .locals 0

    iput-object p1, p0, Lgb2;->i:LF7;

    iput-object p2, p0, Lgb2;->j:LXa2;

    iput-boolean p3, p0, Lgb2;->k:Z

    iput p4, p0, Lgb2;->l:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, Lgb2;->l:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, Lgb2;->i:LF7;

    iget-object v1, p0, Lgb2;->j:LXa2;

    iget-boolean v2, p0, Lgb2;->k:Z

    invoke-static {v0, v1, v2, p1, p2}, Lvb2;->b(LF7;LXa2;ZLXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
