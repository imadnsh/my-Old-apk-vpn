.class public abstract LSY1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Z

.field public static final b:LRY1;

.field public static final c:LRY1;

.field public static final d:LNY1$a;

.field public static final e:LOY1$a;

.field public static final f:LPY1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    const-string v2, "java.sql.Date"

    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    move v2, v1

    goto :goto_0

    :catch_0
    move v2, v0

    :goto_0
    sput-boolean v2, LSY1;->a:Z

    if-eqz v2, :cond_0

    new-instance v2, LRY1;

    const-class v3, Ljava/sql/Date;

    invoke-direct {v2, v3, v0}, LRY1;-><init>(Ljava/lang/Class;I)V

    sput-object v2, LSY1;->b:LRY1;

    new-instance v0, LRY1;

    const-class v2, Ljava/sql/Timestamp;

    invoke-direct {v0, v2, v1}, LRY1;-><init>(Ljava/lang/Class;I)V

    sput-object v0, LSY1;->c:LRY1;

    sget-object v0, LNY1;->b:LNY1$a;

    sput-object v0, LSY1;->d:LNY1$a;

    sget-object v0, LOY1;->b:LOY1$a;

    sput-object v0, LSY1;->e:LOY1$a;

    sget-object v0, LQY1;->b:LPY1;

    sput-object v0, LSY1;->f:LPY1;

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    sput-object v0, LSY1;->b:LRY1;

    sput-object v0, LSY1;->c:LRY1;

    sput-object v0, LSY1;->d:LNY1$a;

    sput-object v0, LSY1;->e:LOY1$a;

    sput-object v0, LSY1;->f:LPY1;

    :goto_1
    return-void
.end method
