.class public final synthetic Lw30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Z

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lh11;ZLkotlin/jvm/functions/Function1;ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw30;->a:Lh11;

    iput-boolean p2, p0, Lw30;->b:Z

    iput-object p3, p0, Lw30;->c:Lkotlin/jvm/functions/Function1;

    iput-boolean p4, p0, Lw30;->d:Z

    iput p5, p0, Lw30;->e:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lw30;->e:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v0, p0, Lw30;->a:Lh11;

    iget-boolean v1, p0, Lw30;->b:Z

    iget-object v2, p0, Lw30;->c:Lkotlin/jvm/functions/Function1;

    iget-boolean v3, p0, Lw30;->d:Z

    invoke-static/range {v0 .. v5}, Laz0;->a(Lh11;ZLkotlin/jvm/functions/Function1;ZLXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
