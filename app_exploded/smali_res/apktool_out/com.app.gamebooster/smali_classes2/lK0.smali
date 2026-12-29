.class public final synthetic LlK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:LFi0;

.field public final synthetic b:Lh11;

.field public final synthetic c:LHK0;

.field public final synthetic d:Lrk1;

.field public final synthetic e:LKh;

.field public final synthetic f:LIh;

.field public final synthetic g:La90;

.field public final synthetic h:Z

.field public final synthetic i:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(LFi0;Lh11;LHK0;Lrk1;LKh;LIh;La90;ZLkotlin/jvm/functions/Function1;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlK0;->a:LFi0;

    iput-object p2, p0, LlK0;->b:Lh11;

    iput-object p3, p0, LlK0;->c:LHK0;

    iput-object p4, p0, LlK0;->d:Lrk1;

    iput-object p5, p0, LlK0;->e:LKh;

    iput-object p6, p0, LlK0;->f:LIh;

    iput-object p7, p0, LlK0;->g:La90;

    iput-boolean p8, p0, LlK0;->h:Z

    iput-object p9, p0, LlK0;->i:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    move-object v9, p1

    check-cast v9, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const p1, 0x1b0001

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v10

    iget-object v0, p0, LlK0;->a:LFi0;

    iget-object v1, p0, LlK0;->b:Lh11;

    iget-object v2, p0, LlK0;->c:LHK0;

    iget-object v3, p0, LlK0;->d:Lrk1;

    iget-object v4, p0, LlK0;->e:LKh;

    iget-object v5, p0, LlK0;->f:LIh;

    iget-object v6, p0, LlK0;->g:La90;

    iget-boolean v7, p0, LlK0;->h:Z

    iget-object v8, p0, LlK0;->i:Lkotlin/jvm/functions/Function1;

    invoke-static/range {v0 .. v10}, LQF0;->c(LFi0;Lh11;LHK0;Lrk1;LKh;LIh;La90;ZLkotlin/jvm/functions/Function1;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
