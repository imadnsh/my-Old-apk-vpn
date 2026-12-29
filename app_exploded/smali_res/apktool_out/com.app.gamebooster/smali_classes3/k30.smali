.class public final synthetic Lk30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Lkotlin/jvm/functions/Function1;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lh11;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk30;->a:Lh11;

    iput-object p2, p0, Lk30;->b:Ljava/lang/String;

    iput-object p3, p0, Lk30;->c:Ljava/lang/String;

    iput-boolean p4, p0, Lk30;->d:Z

    iput-boolean p5, p0, Lk30;->e:Z

    iput-object p6, p0, Lk30;->f:Lkotlin/jvm/functions/Function1;

    iput p8, p0, Lk30;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-object v0, p0, Lk30;->a:Lh11;

    iget-object v1, p0, Lk30;->b:Ljava/lang/String;

    iget-object v2, p0, Lk30;->c:Ljava/lang/String;

    iget-boolean v3, p0, Lk30;->d:Z

    iget-boolean v4, p0, Lk30;->e:Z

    iget-object v5, p0, Lk30;->f:Lkotlin/jvm/functions/Function1;

    iget v8, p0, Lk30;->g:I

    invoke-static/range {v0 .. v8}, Lrh0;->c(Lh11;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
