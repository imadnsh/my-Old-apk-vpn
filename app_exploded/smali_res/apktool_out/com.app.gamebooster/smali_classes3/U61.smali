.class public final LU61;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Landroid/content/Context;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;

.field public i:I


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;LyF;)V
    .locals 0

    iput-object p1, p0, LU61;->h:Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LU61;->g:Ljava/lang/Object;

    iget p1, p0, LU61;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LU61;->i:I

    iget-object p1, p0, LU61;->h:Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;->access$refreshAllWidgets(Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;Landroid/content/Context;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
