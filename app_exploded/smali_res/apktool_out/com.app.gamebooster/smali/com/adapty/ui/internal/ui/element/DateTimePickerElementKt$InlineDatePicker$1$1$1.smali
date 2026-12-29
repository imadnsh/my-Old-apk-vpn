.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $state:LPL;


# direct methods
.method public constructor <init>(LPL;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$1;->$state:LPL;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$1;->$state:LPL;

    check-cast v0, LQL;

    invoke-virtual {v0}, LQL;->b()Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$1;->invoke()Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method
