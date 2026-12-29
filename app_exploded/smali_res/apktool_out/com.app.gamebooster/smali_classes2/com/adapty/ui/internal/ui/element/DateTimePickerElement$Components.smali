.class public final Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Components"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0017\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\u0007\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;",
        "",
        "date",
        "",
        "hourAndMinute",
        "(ZZ)V",
        "getDate",
        "()Z",
        "getHourAndMinute",
        "Companion",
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


# static fields
.field public static final $stable:I

.field public static final Companion:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components$Companion;

.field private static final Default:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;


# instance fields
.field private final date:Z

.field private final hourAndMinute:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->Companion:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components$Companion;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    const/4 v1, 0x1

    invoke-direct {v0, v1, v1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;-><init>(ZZ)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->Default:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    return-void
.end method

.method public constructor <init>(ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->date:Z

    iput-boolean p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->hourAndMinute:Z

    return-void
.end method

.method public static final synthetic access$getDefault$cp()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->Default:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    return-object v0
.end method


# virtual methods
.method public final getDate()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->date:Z

    return v0
.end method

.method public final getHourAndMinute()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;->hourAndMinute:Z

    return v0
.end method
