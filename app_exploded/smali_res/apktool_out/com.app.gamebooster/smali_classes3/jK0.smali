.class public final synthetic LjK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:LxM0;

.field public final synthetic c:Lrk1;

.field public final synthetic d:LIh;

.field public final synthetic e:Ln7;

.field public final synthetic f:La90;

.field public final synthetic g:Z

.field public final synthetic h:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lh11;LxM0;Lrk1;LIh;Ln7;La90;ZLkotlin/jvm/functions/Function1;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LjK0;->a:Lh11;

    iput-object p2, p0, LjK0;->b:LxM0;

    iput-object p3, p0, LjK0;->c:Lrk1;

    iput-object p4, p0, LjK0;->d:LIh;

    iput-object p5, p0, LjK0;->e:Ln7;

    iput-object p6, p0, LjK0;->f:La90;

    iput-boolean p7, p0, LjK0;->g:Z

    iput-object p8, p0, LjK0;->h:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v8, p1

    check-cast v8, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v9

    iget-object v0, p0, LjK0;->a:Lh11;

    iget-object v1, p0, LjK0;->b:LxM0;

    iget-object v2, p0, LjK0;->c:Lrk1;

    iget-object v3, p0, LjK0;->d:LIh;

    iget-object v4, p0, LjK0;->e:Ln7;

    iget-object v5, p0, LjK0;->f:La90;

    iget-boolean v6, p0, LjK0;->g:Z

    iget-object v7, p0, LjK0;->h:Lkotlin/jvm/functions/Function1;

    invoke-static/range {v0 .. v9}, LGz0;->m(Lh11;LxM0;Lrk1;LIh;Ln7;La90;ZLkotlin/jvm/functions/Function1;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
