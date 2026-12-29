.class public final Lcom/adapty/ui/internal/store/UiState;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001d\u0008\u0080\u0008\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0008\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000c\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0012J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000cH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010\'\u001a\u00020\u000fH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003Jm\u0010)\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0014\u0008\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00082\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000c2\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000f2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001J\u0013\u0010*\u001a\u00020\u00032\u0008\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020\u000fH\u00d6\u0001J\t\u0010-\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0002\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u001eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006."
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/UiState;",
        "",
        "isLoading",
        "",
        "flowShown",
        "scrollCommand",
        "Lcom/adapty/ui/internal/store/ScrollCommand;",
        "timerCommands",
        "",
        "",
        "Lcom/adapty/ui/internal/store/TimerSetCommand;",
        "focusCommand",
        "Lcom/adapty/ui/internal/store/FocusCommand;",
        "currentFocusId",
        "focusGeneration",
        "",
        "alertDialog",
        "Lcom/adapty/ui/internal/store/AlertDialogState;",
        "(ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;)V",
        "getAlertDialog",
        "()Lcom/adapty/ui/internal/store/AlertDialogState;",
        "getCurrentFocusId",
        "()Ljava/lang/String;",
        "getFlowShown",
        "()Z",
        "getFocusCommand",
        "()Lcom/adapty/ui/internal/store/FocusCommand;",
        "getFocusGeneration",
        "()I",
        "getScrollCommand",
        "()Lcom/adapty/ui/internal/store/ScrollCommand;",
        "getTimerCommands",
        "()Ljava/util/Map;",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "copy",
        "equals",
        "other",
        "hashCode",
        "toString",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final alertDialog:Lcom/adapty/ui/internal/store/AlertDialogState;

.field private final currentFocusId:Ljava/lang/String;

.field private final flowShown:Z

.field private final focusCommand:Lcom/adapty/ui/internal/store/FocusCommand;

.field private final focusGeneration:I

.field private final isLoading:Z

.field private final scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

.field private final timerCommands:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/store/TimerSetCommand;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lcom/adapty/ui/internal/store/ScrollCommand;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/store/TimerSetCommand;",
            ">;",
            "Lcom/adapty/ui/internal/store/FocusCommand;",
            "Ljava/lang/String;",
            "I",
            "Lcom/adapty/ui/internal/store/AlertDialogState;",
            ")V"
        }
    .end annotation

    const-string v0, "timerCommands"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p1, p0, Lcom/adapty/ui/internal/store/UiState;->isLoading:Z

    .line 3
    iput-boolean p2, p0, Lcom/adapty/ui/internal/store/UiState;->flowShown:Z

    .line 4
    iput-object p3, p0, Lcom/adapty/ui/internal/store/UiState;->scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    .line 5
    iput-object p4, p0, Lcom/adapty/ui/internal/store/UiState;->timerCommands:Ljava/util/Map;

    .line 6
    iput-object p5, p0, Lcom/adapty/ui/internal/store/UiState;->focusCommand:Lcom/adapty/ui/internal/store/FocusCommand;

    .line 7
    iput-object p6, p0, Lcom/adapty/ui/internal/store/UiState;->currentFocusId:Ljava/lang/String;

    .line 8
    iput p7, p0, Lcom/adapty/ui/internal/store/UiState;->focusGeneration:I

    .line 9
    iput-object p8, p0, Lcom/adapty/ui/internal/store/UiState;->alertDialog:Lcom/adapty/ui/internal/store/AlertDialogState;

    return-void
.end method

.method public synthetic constructor <init>(ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p10, p9, 0x4

    const/4 v0, 0x0

    if-eqz p10, :cond_0

    move-object p3, v0

    :cond_0
    and-int/lit8 p10, p9, 0x8

    if-eqz p10, :cond_1

    .line 10
    sget-object p4, Lt00;->a:Lt00;

    :cond_1
    and-int/lit8 p10, p9, 0x10

    if-eqz p10, :cond_2

    move-object p5, v0

    :cond_2
    and-int/lit8 p10, p9, 0x20

    if-eqz p10, :cond_3

    move-object p6, v0

    :cond_3
    and-int/lit8 p10, p9, 0x40

    if-eqz p10, :cond_4

    const/4 p7, 0x0

    :cond_4
    and-int/lit16 p9, p9, 0x80

    if-eqz p9, :cond_5

    move-object p9, v0

    :goto_0
    move p8, p7

    move-object p7, p6

    move-object p6, p5

    move-object p5, p4

    move-object p4, p3

    move p3, p2

    move p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_5
    move-object p9, p8

    goto :goto_0

    .line 11
    :goto_1
    invoke-direct/range {p1 .. p9}, Lcom/adapty/ui/internal/store/UiState;-><init>(ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;
    .locals 0

    and-int/lit8 p10, p9, 0x1

    if-eqz p10, :cond_0

    iget-boolean p1, p0, Lcom/adapty/ui/internal/store/UiState;->isLoading:Z

    :cond_0
    and-int/lit8 p10, p9, 0x2

    if-eqz p10, :cond_1

    iget-boolean p2, p0, Lcom/adapty/ui/internal/store/UiState;->flowShown:Z

    :cond_1
    and-int/lit8 p10, p9, 0x4

    if-eqz p10, :cond_2

    iget-object p3, p0, Lcom/adapty/ui/internal/store/UiState;->scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    :cond_2
    and-int/lit8 p10, p9, 0x8

    if-eqz p10, :cond_3

    iget-object p4, p0, Lcom/adapty/ui/internal/store/UiState;->timerCommands:Ljava/util/Map;

    :cond_3
    and-int/lit8 p10, p9, 0x10

    if-eqz p10, :cond_4

    iget-object p5, p0, Lcom/adapty/ui/internal/store/UiState;->focusCommand:Lcom/adapty/ui/internal/store/FocusCommand;

    :cond_4
    and-int/lit8 p10, p9, 0x20

    if-eqz p10, :cond_5

    iget-object p6, p0, Lcom/adapty/ui/internal/store/UiState;->currentFocusId:Ljava/lang/String;

    :cond_5
    and-int/lit8 p10, p9, 0x40

    if-eqz p10, :cond_6

    iget p7, p0, Lcom/adapty/ui/internal/store/UiState;->focusGeneration:I

    :cond_6
    and-int/lit16 p9, p9, 0x80

    if-eqz p9, :cond_7

    iget-object p8, p0, Lcom/adapty/ui/internal/store/UiState;->alertDialog:Lcom/adapty/ui/internal/store/AlertDialogState;

    :cond_7
    move p9, p7

    move-object p10, p8

    move-object p7, p5

    move-object p8, p6

    move-object p5, p3

    move-object p6, p4

    move p3, p1

    move p4, p2

    move-object p2, p0

    invoke-virtual/range {p2 .. p10}, Lcom/adapty/ui/internal/store/UiState;->copy(ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/store/UiState;->isLoading:Z

    return v0
.end method

.method public final component2()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/store/UiState;->flowShown:Z

    return v0
.end method

.method public final component3()Lcom/adapty/ui/internal/store/ScrollCommand;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    return-object v0
.end method

.method public final component4()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/store/TimerSetCommand;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->timerCommands:Ljava/util/Map;

    return-object v0
.end method

.method public final component5()Lcom/adapty/ui/internal/store/FocusCommand;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->focusCommand:Lcom/adapty/ui/internal/store/FocusCommand;

    return-object v0
.end method

.method public final component6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->currentFocusId:Ljava/lang/String;

    return-object v0
.end method

.method public final component7()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/store/UiState;->focusGeneration:I

    return v0
.end method

.method public final component8()Lcom/adapty/ui/internal/store/AlertDialogState;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->alertDialog:Lcom/adapty/ui/internal/store/AlertDialogState;

    return-object v0
.end method

.method public final copy(ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;)Lcom/adapty/ui/internal/store/UiState;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lcom/adapty/ui/internal/store/ScrollCommand;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/store/TimerSetCommand;",
            ">;",
            "Lcom/adapty/ui/internal/store/FocusCommand;",
            "Ljava/lang/String;",
            "I",
            "Lcom/adapty/ui/internal/store/AlertDialogState;",
            ")",
            "Lcom/adapty/ui/internal/store/UiState;"
        }
    .end annotation

    const-string v0, "timerCommands"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/store/UiState;

    move v2, p1

    move v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    invoke-direct/range {v1 .. v9}, Lcom/adapty/ui/internal/store/UiState;-><init>(ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;)V

    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/store/UiState;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/store/UiState;

    iget-boolean v1, p0, Lcom/adapty/ui/internal/store/UiState;->isLoading:Z

    iget-boolean v3, p1, Lcom/adapty/ui/internal/store/UiState;->isLoading:Z

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-boolean v1, p0, Lcom/adapty/ui/internal/store/UiState;->flowShown:Z

    iget-boolean v3, p1, Lcom/adapty/ui/internal/store/UiState;->flowShown:Z

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/UiState;->scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->timerCommands:Ljava/util/Map;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/UiState;->timerCommands:Ljava/util/Map;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->focusCommand:Lcom/adapty/ui/internal/store/FocusCommand;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/UiState;->focusCommand:Lcom/adapty/ui/internal/store/FocusCommand;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->currentFocusId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/UiState;->currentFocusId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget v1, p0, Lcom/adapty/ui/internal/store/UiState;->focusGeneration:I

    iget v3, p1, Lcom/adapty/ui/internal/store/UiState;->focusGeneration:I

    if-eq v1, v3, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->alertDialog:Lcom/adapty/ui/internal/store/AlertDialogState;

    iget-object p1, p1, Lcom/adapty/ui/internal/store/UiState;->alertDialog:Lcom/adapty/ui/internal/store/AlertDialogState;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    return v2

    :cond_9
    return v0
.end method

.method public final getAlertDialog()Lcom/adapty/ui/internal/store/AlertDialogState;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->alertDialog:Lcom/adapty/ui/internal/store/AlertDialogState;

    return-object v0
.end method

.method public final getCurrentFocusId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->currentFocusId:Ljava/lang/String;

    return-object v0
.end method

.method public final getFlowShown()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/store/UiState;->flowShown:Z

    return v0
.end method

.method public final getFocusCommand()Lcom/adapty/ui/internal/store/FocusCommand;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->focusCommand:Lcom/adapty/ui/internal/store/FocusCommand;

    return-object v0
.end method

.method public final getFocusGeneration()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/store/UiState;->focusGeneration:I

    return v0
.end method

.method public final getScrollCommand()Lcom/adapty/ui/internal/store/ScrollCommand;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    return-object v0
.end method

.method public final getTimerCommands()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/store/TimerSetCommand;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/UiState;->timerCommands:Ljava/util/Map;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-boolean v0, p0, Lcom/adapty/ui/internal/store/UiState;->isLoading:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v0, v1

    :cond_0
    const/16 v2, 0x1f

    mul-int/2addr v0, v2

    iget-boolean v3, p0, Lcom/adapty/ui/internal/store/UiState;->flowShown:Z

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    move v1, v3

    :goto_0
    add-int/2addr v0, v1

    mul-int/2addr v0, v2

    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    const/4 v3, 0x0

    if-nez v1, :cond_2

    move v1, v3

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ScrollCommand;->hashCode()I

    move-result v1

    :goto_1
    add-int/2addr v0, v1

    mul-int/2addr v0, v2

    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->timerCommands:Ljava/util/Map;

    invoke-static {v0, v2, v1}, LLz;->e(IILjava/util/Map;)I

    move-result v0

    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->focusCommand:Lcom/adapty/ui/internal/store/FocusCommand;

    if-nez v1, :cond_3

    move v1, v3

    goto :goto_2

    :cond_3
    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/FocusCommand;->hashCode()I

    move-result v1

    :goto_2
    add-int/2addr v0, v1

    mul-int/2addr v0, v2

    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->currentFocusId:Ljava/lang/String;

    if-nez v1, :cond_4

    move v1, v3

    goto :goto_3

    :cond_4
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_3
    add-int/2addr v0, v1

    mul-int/2addr v0, v2

    iget v1, p0, Lcom/adapty/ui/internal/store/UiState;->focusGeneration:I

    invoke-static {v1, v0, v2}, LGD0;->a(III)I

    move-result v0

    iget-object v1, p0, Lcom/adapty/ui/internal/store/UiState;->alertDialog:Lcom/adapty/ui/internal/store/AlertDialogState;

    if-nez v1, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/AlertDialogState;->hashCode()I

    move-result v3

    :goto_4
    add-int/2addr v0, v3

    return v0
.end method

.method public final isLoading()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/store/UiState;->isLoading:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 10

    iget-boolean v0, p0, Lcom/adapty/ui/internal/store/UiState;->isLoading:Z

    iget-boolean v1, p0, Lcom/adapty/ui/internal/store/UiState;->flowShown:Z

    iget-object v2, p0, Lcom/adapty/ui/internal/store/UiState;->scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/UiState;->timerCommands:Ljava/util/Map;

    iget-object v4, p0, Lcom/adapty/ui/internal/store/UiState;->focusCommand:Lcom/adapty/ui/internal/store/FocusCommand;

    iget-object v5, p0, Lcom/adapty/ui/internal/store/UiState;->currentFocusId:Ljava/lang/String;

    iget v6, p0, Lcom/adapty/ui/internal/store/UiState;->focusGeneration:I

    iget-object v7, p0, Lcom/adapty/ui/internal/store/UiState;->alertDialog:Lcom/adapty/ui/internal/store/AlertDialogState;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "UiState(isLoading="

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", flowShown="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", scrollCommand="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", timerCommands="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", focusCommand="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", currentFocusId="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", focusGeneration="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", alertDialog="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
